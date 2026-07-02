package com.bank.mapper;

import com.bank.entity.Customer;
import org.apache.ibatis.annotations.Mapper;

import java.util.List;

@Mapper
public interface CustomerMapper {
    List<Customer> findAll();

    Customer findById(Integer customerID);

    Customer findByPid(String pid);

    int insert(Customer customer);
}
