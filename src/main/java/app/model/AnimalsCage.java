package app.model;

import org.springframework.beans.factory.FactoryBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
public class AnimalsCage implements FactoryBean<Object> {

    @Autowired
    @Qualifier("timer")
    private Timer timer;


    @Qualifier("dog")
    @Autowired
    private Animal animal;
    


    public void whatAnimalSay() {
        System.out.println("Say:");
        System.out.println(animal.toString());
        System.out.println("At:");
        System.out.println(timer.getTime());
        //System.out.println(new Timer().getTime());
        System.out.println("________________________");
    }

    @Override
    public Object getObject() throws Exception {
        return animal;
    }

    @Override
    public Class<?> getObjectType() {
        return Animal.class;
    }

    @Override
    public boolean isSingleton() {
        return true;
    }



    public Long getTimer() {
        return timer.getTime();
    }

}
