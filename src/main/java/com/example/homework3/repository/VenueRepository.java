package com.example.homework3.repository;
import com.example.homework3.model.entity.Venue;
import com.example.homework3.model.request.VenueRequest;
import org.apache.ibatis.annotations.*;
import java.util.List;

@Mapper
public interface VenueRepository {


    @Results(id = "venueMap", value = {
            @Result(property = "venueId", column = "venue_id"),
            @Result(property = "venueName", column = "venue_name"),

    })

    @Select("""
            select * from venues
limit #{size}
offset (#{page} - 1) * #{size}
    """)
    List<Venue> getAllVenue(@Param("page") Integer page, @Param("size") Integer size);


    @ResultMap("venueMap")
    @Select("""
            
select * from venues where venue_id = #{venueId} 
""")
    Venue getVenueById(Integer venueId);


@ResultMap("venueMap")
@Select("""
    insert into venues(venue_name, location)
        values (#{req.venueName}, #{req.location})
        returning *
    """)
Venue createVenue(@Param("req") VenueRequest venueRequest);

    @ResultMap("venueMap")
    @Select("""
        delete from venues
        where venue_id = #{venueId}
        returning *
    """)
    Venue deleteVenueById(Integer venueId);


    @ResultMap("venueMap")
    @Select("""
        update venues
        set venue_name = #{req.venueName},
            location = #{req.location}
        where venue_id = #{id}
        returning *
    """)
    Venue updateVenueById(@Param("id") Integer venueId, @Param("req") VenueRequest venueRequest);

    @Select("""
    select count(*) > 0 from venues where venue_name = #{name}
    """)
    boolean existsByName(String name);


}
