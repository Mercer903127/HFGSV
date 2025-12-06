package hfgsv.app.proto.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hfgsv.app.proto.service.Proto01Service;
import hfgsv.db.entity.amg.AMGUser;
import hfgsv.db.mapper.entityMapper.amg.AMGUserMapper;

@Service
public class Proto01ServiceImpl implements Proto01Service {
	@Autowired
	private AMGUserMapper amgUserMapper;

	@Override
	public List<AMGUser> protoSearch(){
		return amgUserMapper.selectAll();
	}
}
