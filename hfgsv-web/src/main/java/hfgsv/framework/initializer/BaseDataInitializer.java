package hfgsv.framework.initializer;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import hfgsv.db.entity.amg.AMGDepartment;
import hfgsv.db.entity.amz.AMZAuthority;
import hfgsv.db.entity.amz.AMZCode;
import hfgsv.db.entity.amz.AMZMessage;
import hfgsv.db.mapper.entityMapper.amg.AMGDepartmentMapper;
import hfgsv.db.mapper.entityMapper.amz.AMZAuthorityMapper;
import hfgsv.db.mapper.entityMapper.amz.AMZCodeMapper;
import hfgsv.db.mapper.entityMapper.amz.AMZMessageMapper;
import hfgsv.framework.manager.AuthorityManager;
import hfgsv.framework.manager.CodeManager;
import hfgsv.framework.manager.DepartmentManager;
import hfgsv.framework.manager.MessageManager;

@Component
public class BaseDataInitializer implements CommandLineRunner {

	@Autowired
	AMZAuthorityMapper authMapper;

	@Autowired
	AMZCodeMapper codeMapper;

	@Autowired
	AMGDepartmentMapper depMapper;

	@Autowired
	AMZMessageMapper msgMapper;

	@Override
	public void run(String... args) throws Exception {
		initializeMessage();
		initializeAuthority();
		initializeCode();
		initializeDepartment();
	}

	public void initializeMessage() {
		List<AMZMessage> msgList = msgMapper.selectAll(null);

		MessageManager.clear();
		MessageManager.init(msgList);
	}

	public void initializeAuthority() {
		List<AMZAuthority> authorityList = authMapper.selectAuthorityList();

		// 3. 存入静态Map（先清空旧数据）
		AuthorityManager.clear();
		AuthorityManager.init(authorityList);
	}

	public void initializeCode() {
		// 1. 从数据库查询所有AMZCode数据（替换空列表，实际项目中用mapper查询）
		List<AMZCode> codeList = codeMapper.selectValidCodeList();

		CodeManager.clear();
		CodeManager.init(codeList);
	}

	public void initializeDepartment() {
		List<AMGDepartment> depList = depMapper.selectAllValid();

		DepartmentManager.clear();
		DepartmentManager.init(depList);
	}
}
