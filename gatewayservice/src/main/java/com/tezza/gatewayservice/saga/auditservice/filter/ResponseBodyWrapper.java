package com.tezza.gatewayservice.saga.auditservice.filter;

import jakarta.servlet.ServletOutputStream;
import jakarta.servlet.WriteListener;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpServletResponseWrapper;

import java.io.*;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;

public class ResponseBodyWrapper extends HttpServletResponseWrapper {

    private final int maxBytes;
    private final ByteArrayOutputStream copyByteArrayOutputStream = new ByteArrayOutputStream();
    private boolean truncated;

    private ServletOutputStream servletOutputStream;
    private PrintWriter printWriter;

    public ResponseBodyWrapper(HttpServletResponse response, int maxBytes) {
        super(response);
        this.maxBytes = maxBytes;
    }

    @Override
    public ServletOutputStream getOutputStream() throws IOException {
        if (servletOutputStream != null) return servletOutputStream;

        ServletOutputStream target = getResponse().getOutputStream();
        servletOutputStream = new ServletOutputStream() {
            @Override
            public void write(int b) throws IOException {
                target.write(b);
                writeCopy(new byte[]{(byte) b}, 0, 1);
            }

            @Override
            public void write(byte[] b, int off, int len) throws IOException {
                target.write(b, off, len);
                writeCopy(b, off, len);
            }

            private void writeCopy(byte[] b, int off, int len) {
                int remaining = maxBytes - copyByteArrayOutputStream.size();
                if (remaining <= 0) {
                    truncated = true;
                    return;
                }
                int toWrite = Math.min(len, remaining);
                copyByteArrayOutputStream.write(b, off, toWrite);
                if (toWrite < len) truncated = true;
            }

            @Override public boolean isReady() { return true; }
            @Override public void setWriteListener(WriteListener listener) {}
        };

        return servletOutputStream;
    }

    @Override
    public PrintWriter getWriter() throws IOException {
        if (printWriter != null) return printWriter;
        printWriter = new PrintWriter(new OutputStreamWriter(getOutputStream(), resolveCharset()), true);
        return printWriter;
    }

    public String getBodyAsString() {
        String s = copyByteArrayOutputStream.toString(resolveCharset());
        return truncated ? s + "…(truncated)" : s;
    }

    private Charset resolveCharset() {
        try {
            String enc = getCharacterEncoding();
            if (enc != null) return Charset.forName(enc);
        } catch (Exception ignored) {}
        return StandardCharsets.UTF_8;
    }
}
