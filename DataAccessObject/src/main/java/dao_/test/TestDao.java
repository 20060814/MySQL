package dao_.test;

import dao_.dao.ActorDao;
import dao_.domain.Actor;
import org.junit.Test;

import java.util.List;

public class TestDao {
    @Test
    //测试ActorDao 对 Actor crud 操作
    public void testActorDao() {

        ActorDao actorDao = new ActorDao();
        //查询
        List<Actor> actors = actorDao.queryMulti("select * from actor where id >= ?", Actor.class, 2);
        System.out.println("查询多行结果:");
        for (Actor actor : actors) {
            System.out.println(actor);
        }
        //查询单行记录
        Actor actor = actorDao.querySingle("select * from actor where id = ?", Actor.class, 2);
        System.out.println("查询单行结果:");
        System.out.println(actor);
        //查询单行单列
        Object o = actorDao.queryScalar("select name from Actor where id = ?", 2);
        System.out.println("查询单行单列:");
        System.out.println(o);
        //dml操作
        int affectRows = actorDao.update("insert into actor values(null,?,?,?,?)", "张无忌", "男", "2000-02-02", "999");
        System.out.println(affectRows > 0 ? "执行成功" : "没有影响到表");

    }
}
