package hfgsv.db.mapper.entityMapper.amz;

import java.util.List;

import hfgsv.db.entity.amz.AMZCode;

public interface AMZCodeMapper {
    List<AMZCode> selectValidCodeList();
}
