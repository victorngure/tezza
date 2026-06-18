package com.tezza.gatewayservice.saga.auditservice.filter;

import jakarta.servlet.ReadListener;
import jakarta.servlet.ServletInputStream;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class RequestBodyWrapper extends HttpServletRequestWrapper {

    private final byte[] cached;
    private final boolean truncated;
    private final Charset charset;

    public RequestBodyWrapper(HttpServletRequest request, int maxBytes) throws IOException {
        super(request);

        this.charset = resolveCharset(request);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(Math.min(maxBytes, 4096));

        try (InputStream is = request.getInputStream()) {
            byte[] buf = new byte[2048];
            int total = 0;
            int read;
            boolean wasTruncated = false;

            while ((read = is.read(buf)) != -1) {
                int allowed = Math.max(0, maxBytes - total);
                if (allowed == 0) {
                    wasTruncated = true;
                    continue;
                }
                int toWrite = Math.min(read, allowed);
                byteArrayOutputStream.write(buf, 0, toWrite);
                total += toWrite;
                if (toWrite < read) wasTruncated = true;
            }

            this.cached = byteArrayOutputStream.toByteArray();
            this.truncated = wasTruncated;
        }
    }

    @Override
    public ServletInputStream getInputStream() {
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(cached);
        return new ServletInputStream() {
            @Override public boolean isFinished() { return byteArrayInputStream.available() == 0; }
            @Override public boolean isReady() { return true; }
            @Override public void setReadListener(ReadListener listener) {}
            @Override public int read() { return byteArrayInputStream.read(); }
        };
    }

    public String getBodyAsString() {
        String s = new String(cached, charset);
        return truncated ? s + "…(truncated)" : s;
    }

    private static Charset resolveCharset(HttpServletRequest request) {
        try {
            String enc = request.getCharacterEncoding();
            if (enc != null) return Charset.forName(enc);
        } catch (Exception ignored) {}
        return StandardCharsets.UTF_8;
    }
}