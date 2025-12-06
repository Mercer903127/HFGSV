package hfgsv.app.amz.service.impl;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import hfgsv.app.amz.form.AMZ03S02Form;
import hfgsv.app.amz.service.AMZ03S02InsertService;
import hfgsv.db.entity.amg.AMGUser;
import hfgsv.db.mapper.entityMapper.amg.AMGUserMapper;

@Service
public class AMZ03S02InsertServiceImpl implements AMZ03S02InsertService {
	@Autowired
	private AMGUserMapper amgUserMapper;

	public int insertUser(AMZ03S02Form form) {
		AMGUser newUser = new AMGUser();
		BeanUtils.copyProperties(form, newUser);
		newUser.setUserPwd("000000");
		newUser.setDelFlg("1");

		return amgUserMapper.insert(newUser);
	}
}
