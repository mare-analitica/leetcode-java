package br.com.mareanalitica.leetcode.listaligada;

import br.com.mareanalitica.leetcode.comum.ListNode;

/** 141. Linked List Cycle: https://leetcode.com/problems/linked-list-cycle/ */
public class LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        ListNode lento = head;
        ListNode rapido = head;
        while (rapido != null && rapido.next != null) {
            lento = lento.next;
            rapido = rapido.next.next;
            if (lento == rapido) return true;
        }
        return false;
    }
}
