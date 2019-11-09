import com.yr.net.ad.dao.DeviceInfoMapper;
import com.yr.net.ad.model.DeviceInfo;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration("classpath:application-db.xml")
public class MysqlConnect {

    @Autowired
    DeviceInfoMapper deviceInfoMapper;

    @Test
        public void cc(){
        DeviceInfo deviceInfo = deviceInfoMapper.selectByPrimaryKey(2L);
        System.out.println(deviceInfo.getId().toString()+ "+++++++");
    }

}
