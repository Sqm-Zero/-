package com.sqm.service;

import com.baomidou.mybatisplus.extension.service.IService;
import com.sqm.entity.Shujia;
import com.sqm.entity.User;
import com.sqm.model.Novel;

import java.util.List;
import java.util.Map;

public interface ShujaService extends IService<Shujia> {
    List<Novel> getByName(String id);

    void add(Shujia shujia);

    List<Map<String, Object>> getChars();

    Boolean getShujiaExists(String id);

    void deleteShujia(String id);
}
