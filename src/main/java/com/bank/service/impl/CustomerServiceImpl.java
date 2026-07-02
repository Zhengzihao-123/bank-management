package com.bank.service.impl;

import com.bank.entity.Customer;
import com.bank.mapper.CustomerMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CustomerServiceImpl {

    private final CustomerMapper customerMapper;

    public CustomerServiceImpl(CustomerMapper customerMapper) {
        this.customerMapper = customerMapper;
    }

    public List<Customer> findAll() {
        return customerMapper.findAll();
    }

    public Customer findById(Integer customerID) {
        return customerMapper.findById(customerID);
    }

    /**
     * 开户：先查身份证是否已存在
     */
    @Transactional
    public String openAccount(Customer customer) {
        Customer exist = customerMapper.findByPid(customer.getPid());
        if (exist != null) {
            return "该身份证号已开户";
        }
        customerMapper.insert(customer);
        return "成功";
    }
}
