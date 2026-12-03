package br.com.mareanalitica.leetcode.comum;

import java.util.ArrayList;
import java.util.List;

/** O nó de lista ligada que o LeetCode usa nos problemas de lista. */
public class ListNode {
    public int val;
    public ListNode next;

    public ListNode() {}

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    /** Monta uma lista a partir dos valores, na ordem: of(1, 2, 3) vira 1 -> 2 -> 3. */
    public static ListNode of(int... valores) {
        ListNode inicio = new ListNode();
        ListNode atual = inicio;
        for (int v : valores) {
            atual.next = new ListNode(v);
            atual = atual.next;
        }
        return inicio.next;
    }

    /** Lê a lista de volta para uma List, para comparar nos testes. */
    public static List<Integer> toList(ListNode no) {
        List<Integer> valores = new ArrayList<>();
        for (ListNode atual = no; atual != null; atual = atual.next) {
            valores.add(atual.val);
        }
        return valores;
    }
}
