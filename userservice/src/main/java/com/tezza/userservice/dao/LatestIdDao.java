package com.tezza.userservice.dao;

public interface LatestIdDao<T, ID> {
    Long findLatestId();
}
