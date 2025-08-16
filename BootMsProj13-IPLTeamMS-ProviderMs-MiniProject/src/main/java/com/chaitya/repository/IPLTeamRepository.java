package com.chaitya.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.chaitya.entity.IPLTeam;

public interface IPLTeamRepository extends JpaRepository<IPLTeam, Integer> {

}
