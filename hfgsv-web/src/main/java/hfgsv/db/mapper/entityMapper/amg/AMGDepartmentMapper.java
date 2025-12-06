package hfgsv.db.mapper.entityMapper.amg;

import java.util.List;

import hfgsv.db.entity.amg.AMGDepartment;

public interface AMGDepartmentMapper {
	List<AMGDepartment> selectAll();

	List<AMGDepartment> selectAllValid();

	List<AMGDepartment> selectByParams(AMGDepartment department);

	int insert(AMGDepartment department);

	int update(AMGDepartment department);
}
