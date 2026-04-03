package com.aron.studio.engine.mapper;

import com.aron.studio.engine.data.datasource.req.CreateDatasourceReq;
import com.aron.studio.engine.data.datasource.req.UpdateDatasourceReq;
import com.aron.studio.engine.data.datasource.vo.DatasourceTypeVO;
import com.aron.studio.engine.data.datasource.vo.DatasourceVO;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;
import org.apache.ibatis.annotations.Update;

import java.time.LocalDateTime;
import java.util.List;

@Mapper
public interface DatasourceMapper {

    @Select("""
            <script>
                select type_code as typeCode, 
                       type_name as typeName, 
                       schema_json as schemaJson 
                from studio_engine_datasource_type
                <if test="typeCode != null">
                   where type_code = #{typeCode}
                </if>             
            </script>
            """)
    List<DatasourceTypeVO> selectDatasourceType(@Param("typeCode") String typeCode);

    @Insert("""
            insert into studio_engine_datasource (
                datasource_id,
                datasource_name,
                description,
                datasource_type,
                datasource_version,
                link_json,
                create_user,
                update_user
            ) values (
                #{datasourceId},
                #{req.datasourceName},
                #{req.description},
                #{req.datasourceType},
                #{req.datasourceVersion},
                #{req.linkJson},
                #{userId},
                #{userId}
            )
            """)
    int createDatasource(@Param("datasourceId") Long datasourceId,
                         @Param("req") CreateDatasourceReq req,
                         @Param("userId") Long userId);

    @Update("""
            <script>
                update studio_engine_datasource
                <set>
                    <if test="req.datasourceName != null">
                        datasource_name = #{req.datasourceName},
                    </if>
                    <if test="req.description != null">
                        description = #{req.description},
                    </if>
                    <if test="req.datasourceType != null">
                        datasource_type = #{req.datasourceType},
                    </if>
                    <if test="req.datasourceVersion != null">
                        datasource_version = #{req.datasourceVersion},
                    </if>
                    <if test="req.linkJson != null">
                        link_json = #{req.linkJson},
                    </if>
                    update_user = #{userId}, update_time = #{updateTime}
                </set>
                where datasource_id = #{datasourceId}
                  and delete_id = 0
            </script>
            """)
    int updateDatasource(@Param("datasourceId") Long datasourceId,
                         @Param("req") UpdateDatasourceReq req,
                         @Param("userId") Long userId,
                         @Param("updateTime") LocalDateTime updateTime);

    @Update("""
            update studio_engine_datasource
               set delete_id = datasource_id,
                   update_user = #{userId},
                   update_time = #{updateTime}
             where datasource_id = #{datasourceId}
               and delete_id = 0
            """)
    int deleteDatasource(@Param("datasourceId") Long datasourceId,
                         @Param("userId") Long userId,
                         @Param("updateTime") LocalDateTime updateTime);

    @Select("""
            select d.datasource_id as datasourceId,
                   d.datasource_name as datasourceName,
                   d.description as description,
                   d.datasource_type as datasourceType,
                   d.datasource_version as datasourceVersion,
                   d.link_json as linkJson,
                   d.create_user as createUserId,
                   cu.username as createUsername,
                   d.update_user as updateUserId,
                   uu.username as updateUsername,
                   d.create_time as createTime,
                   d.update_time as updateTime
            from studio_engine_datasource d
            left join sys_user cu
              on d.create_user = cu.user_id
            left join sys_user uu
              on d.update_user = uu.user_id
            where d.delete_id = 0
            order by d.create_time desc
            """)
    List<DatasourceVO> selectDatasource();

}
