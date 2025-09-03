package javacodingwithout8;

public class QueueArray {
	int[] queue = new int[5];
	 int front = 0, rear = 0;
	 void enqueue(int val) {
	 if (rear < queue.length) {
	 queue[rear++] = val;
	 }
	 }
	 int dequeue() {
	 if (front < rear) {
	 return queue[front++];
	 }
	 return -1;
	 }
	 public static void main(String[] args) {
	 QueueArray q = new QueueArray();
	 q.enqueue(10);
	 q.enqueue(20);
	 System.out.println(q.dequeue());
	 }
}
