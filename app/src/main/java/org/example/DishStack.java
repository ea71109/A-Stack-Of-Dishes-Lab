package org.example;

import java.util.NoSuchElementException;

public class DishStack {
    private Dish[] stack;
    private static final int MAX_DISHES = 10;
    private int top;

    public DishStack()
    {
        stack = new Dish[MAX_DISHES];
        this.top = -1;
    }

    public int getMaxDishes() // used for junit tests
    {
        return MAX_DISHES;
    }

    public void push(Dish dish)
    {
        if (dish == null)
        {
            throw new IllegalArgumentException("Cannot push null dish");
        }
        if (top >= MAX_DISHES - 1)
        {
            throw new IllegalStateException("DishStack is full");
        }
        stack[++top] = dish;
    }

    public Dish pop()
    {
        if (isEmpty())
        {
            throw new NoSuchElementException("Nothing to remove");
        }
        Dish dish = stack[top];
        stack[top--] = null;
        return dish;
    }

    public Dish peek()
    {
        return stack[top];
    }

    public int size()
    {
        return top + 1;
    }

    public boolean isEmpty()
    {
        return top == -1;
    }

    public void clear() // extra credit for 1/4 point
    {
        for (int i = 0; i <= top; i++)
        {
            stack[i] = null;
        }
        top = -1;
    }

}
