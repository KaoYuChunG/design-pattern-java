package com.worldline.interview.mediator;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class ChatMediatorTest {
    private ChatMediator chatRoom;
    private ChatUser alice;
    private ChatUser bob;
    private ChatUser charlie;

    @Before
    public void setup() {
        chatRoom = new ChatRoom();

        alice = new ChatUser(chatRoom, "Alice");
        bob = new ChatUser(chatRoom, "Bob");
        charlie = new ChatUser(chatRoom, "Charlie");

        chatRoom.addUser(alice);
        chatRoom.addUser(bob);
        chatRoom.addUser(charlie);
    }

    @Test
    public void testMessageIsReceivedByOthers() {
        alice.send("Hello everyone!");

        // Alice 不會收到自己的訊息
        assertEquals(0, alice.getReceivedMessages().size());

        // Bob 收到 Alice 的訊息
        assertEquals(1, bob.getReceivedMessages().size());
        assertEquals("Alice: Hello everyone!", bob.getReceivedMessages().get(0));

        // Charlie 也收到 Alice 的訊息
        assertEquals(1, charlie.getReceivedMessages().size());
        assertEquals("Alice: Hello everyone!", charlie.getReceivedMessages().get(0));
    }

    @Test
    public void testMultipleMessages() {
        bob.send("Hi Alice");
        charlie.send("Hi Bob");

        assertEquals(2, alice.getReceivedMessages().size());    // from Bob
        assertEquals("Bob: Hi Alice", alice.getReceivedMessages().get(0));

        assertEquals(1, bob.getReceivedMessages().size());      // from Charlie
        assertEquals("Charlie: Hi Bob", bob.getReceivedMessages().get(0));

        assertEquals(1, charlie.getReceivedMessages().size());  // from Bob and Alice
    }

    @Test
    public void testNoMessageSentMeansNoReceive() {
        assertEquals(0, alice.getReceivedMessages().size());
        assertEquals(0, bob.getReceivedMessages().size());
        assertEquals(0, charlie.getReceivedMessages().size());
    }

    @Test
    public void testAddMoreUser() {

        assertEquals(3, chatRoom.getUsers().size());
        ChatUser lucas = new ChatUser(chatRoom, "Lucas");
        chatRoom.addUser(lucas);
        assertEquals(4, chatRoom.getUsers().size());
    }

    @Test
    public void testCreateNewChatRoom() {
        ChatRoom chatRoom1 = new ChatRoom();
        assertEquals(0, chatRoom1.getUsers().size());
        assertEquals(3, chatRoom.getUsers().size());
    }
}
