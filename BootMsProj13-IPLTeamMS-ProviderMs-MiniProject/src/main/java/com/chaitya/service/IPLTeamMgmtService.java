package com.chaitya.service;

import java.util.List;

import com.chaitya.entity.IPLTeam;
import com.chaitya.vo.IPLTeamVO;

public interface IPLTeamMgmtService {
     public  String registerIPLTeam(IPLTeamVO teamVO);
     public   List<IPLTeamVO> getAllTeams();
     public    IPLTeamVO    getTeamById(int teamId)throws Exception;
}
