package org.example.dsa.stackqueue;

/**
 * 将pet和加入的先后顺序关联起来
 */
public class PetWrapper {
    private Pet pet;
    // 越大越后加入到队列中
    private long order;

    public Pet getPet() {
        return pet;
    }

    public void setPet(Pet pet) {
        this.pet = pet;
    }

    public long getOrder() {
        return order;
    }

    public void setOrder(long order) {
        this.order = order;
    }
}
