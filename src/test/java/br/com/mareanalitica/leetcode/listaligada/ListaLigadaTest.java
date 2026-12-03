package br.com.mareanalitica.leetcode.listaligada;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import br.com.mareanalitica.leetcode.comum.ListNode;
import java.util.List;

class ListaLigadaTest {
    @Test
    void reverseLinkedList() {
        ReverseLinkedList s = new ReverseLinkedList();
        assertEquals(List.of(5, 4, 3, 2, 1), ListNode.toList(s.reverseList(ListNode.of(1, 2, 3, 4, 5))));
        assertEquals(List.of(), ListNode.toList(s.reverseList(null)));
    }

    @Test
    void mergeTwoSortedLists() {
        MergeTwoSortedLists s = new MergeTwoSortedLists();
        assertEquals(List.of(1, 1, 2, 3, 4, 4), ListNode.toList(s.mergeTwoLists(ListNode.of(1, 2, 4), ListNode.of(1, 3, 4))));
        assertEquals(List.of(0), ListNode.toList(s.mergeTwoLists(null, ListNode.of(0))));
    }

    @Test
    void linkedListCycle() {
        LinkedListCycle s = new LinkedListCycle();
        ListNode lista = ListNode.of(3, 2, 0, -4);
        assertFalse(s.hasCycle(lista));
        lista.next.next.next.next = lista.next; // o último aponta para o segundo
        assertTrue(s.hasCycle(lista));
        assertFalse(s.hasCycle(null));
    }
}
