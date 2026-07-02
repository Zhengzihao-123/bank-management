package com.bank.mapper;

import com.bank.entity.SavingType;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface SavingTypeMapper {
    List<SavingType> findAll();

    SavingType findById(Integer savingID);
}
