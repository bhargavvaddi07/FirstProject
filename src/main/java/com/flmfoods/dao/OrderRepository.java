package com.flmfoods.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.flmfoods.Model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order,Integer>{

}
