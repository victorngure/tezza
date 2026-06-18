package com.mwananchigo.loanservice.dao;

public interface LatestIdDao<T, ID> {
    Long findLatestId();
}
