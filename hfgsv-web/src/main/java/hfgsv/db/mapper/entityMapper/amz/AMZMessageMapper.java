package hfgsv.db.mapper.entityMapper.amz;

import hfgsv.db.entity.amz.AMZMessage;
import java.util.List;

/**
 * AMZ消息信息表 Mapper接口
 * 对应XML文件：AMZMessageMapper.xml
 */
public interface AMZMessageMapper {

    /**
     * 检索amz_message表全部数据
     * @param amzMessage 检索参数（XML中定义的parameterType，无筛选条件时可传null）
     * @return 所有消息数据列表
     */
    List<AMZMessage> selectAll(AMZMessage amzMessage);

}