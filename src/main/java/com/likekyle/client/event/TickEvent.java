package com.likekyle.client.event;

public class TickEvent extends Event {
    public static class ClientTick extends TickEvent {}
    public static class Pre extends TickEvent {}
    public static class Post extends TickEvent {}
}
