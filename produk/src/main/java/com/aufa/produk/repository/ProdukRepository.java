package com.aufa.produk.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.aufa.produk.model.Produk;

@Repository
public interface ProdukRepository extends JpaRepository<Produk, Long> {

}
