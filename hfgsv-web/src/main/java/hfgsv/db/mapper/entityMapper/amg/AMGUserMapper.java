package hfgsv.db.mapper.entityMapper.amg;

import hfgsv.db.entity.amg.AMGUser;

import java.util.List;

public interface AMGUserMapper {

	AMGUser selectById(String userId);

	List<AMGUser> selectAll();

	List<AMGUser> selectByParams(AMGUser amgUser);

	int insert(AMGUser amgUser);

	int updateById(AMGUser amgUser);

	int deleteById(String userId);
}