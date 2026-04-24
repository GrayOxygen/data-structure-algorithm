package org.example.dsa.stackqueue;

import java.util.LinkedList;
import java.util.Queue;

/**
 * 关键是区分dog和cat的先后顺序
 * <p>
 * tc: O(1), sc: O(n)
 */
public class DogCatQueue {
    private Queue<PetWrapper> dogQueue;
    private Queue<PetWrapper> catQueue;
    private long order = 0;

    DogCatQueue() {
        dogQueue = new LinkedList<>();
        catQueue = new LinkedList<>();
    }

    public void add(Pet pet) {
        PetWrapper petWrapper = new PetWrapper();
        order++;
        petWrapper.setPet(pet);
        petWrapper.setOrder(order);
        if (pet.getType().equals("dog")) {
            dogQueue.offer(petWrapper);
        }
        if (pet.getType().equals("cat")) {
            catQueue.offer(petWrapper);
        }
    }

    public Pet pollAll() {
        if (!dogQueue.isEmpty() && !catQueue.isEmpty()) {
            if (dogQueue.peek().getOrder() < catQueue.peek().getOrder()) {
                return dogQueue.poll().getPet();
            } else {
                return catQueue.poll().getPet();
            }
        } else if (dogQueue.isEmpty()) {
            return catQueue.poll().getPet();
        }
        return dogQueue.poll().getPet();
    }

    public Pet pollDog() {
        if (!dogQueue.isEmpty()) return dogQueue.poll().getPet();
        throw new RuntimeException("dog is empty");
    }

    public Pet pollCat() {
        if (!catQueue.isEmpty()) return catQueue.poll().getPet();
        throw new RuntimeException("cat is empty");
    }

    public boolean isEmpty() {
        return dogQueue.isEmpty() && catQueue.isEmpty();
    }

    public boolean isDogEmpty() {
        return dogQueue.isEmpty();
    }

    public boolean isCatEmpty() {
        return catQueue.isEmpty();
    }

}
