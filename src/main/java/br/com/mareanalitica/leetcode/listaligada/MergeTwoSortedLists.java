package br.com.mareanalitica.leetcode.listaligada;

import br.com.mareanalitica.leetcode.comum.ListNode;

/** 21. Merge Two Sorted Lists: https://leetcode.com/problems/merge-two-sorted-lists/ */
public class MergeTwoSortedLists {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode inicio = new ListNode();
        ListNode fim = inicio;
        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                fim.next = list1;
                list1 = list1.next;
            } else {
                fim.next = list2;
                list2 = list2.next;
            }
            fim = fim.next;
        }
        fim.next = (list1 != null) ? list1 : list2;
        return inicio.next;
    }
}
