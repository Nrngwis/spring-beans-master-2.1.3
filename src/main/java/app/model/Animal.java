package app.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;

public abstract class Animal {
    @Autowired
    private Cat cat;

    @Autowired
    private Dog dog;

    @Autowired
    public void setDog(@Value("#{dog}")Dog dog){
        this.dog = dog;
    }

    @Autowired
    public void setCat(@Value("#{cat}") Cat cat){
        this.cat = cat;
    }
}
