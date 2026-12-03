package br.com.mareanalitica.leetcode.listaligada;

import br.com.mareanalitica.leetcode.comum.ListNode;

/** 206. Reverse Linked List: https://leetcode.com/problems/reverse-linked-list/ */
public class ReverseLinkedList {
    public ListNode reverseList(ListNode head) {
        ListNode anterior = null;
        ListNode atual = head;
        while (atual != null) {
            ListNode proximo = atual.next;
            atual.next = anterior;
            anterior = atual;
            atual = proximo;
        }
        return anterior;
    }
}
