package Stream_api;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FlatMap {
	public static void main(String[] args) {
		List<Integer> l1 = Arrays.asList(3, 5, 1, 6, 8);
		List<Integer> l2 = Arrays.asList(3, 5, 1, 6, 8);

		List<Integer> result1 = Stream.of(l1, l2).flatMap(List::stream).sorted().collect(Collectors.toList());  //// Use collect() to convert a Stream into a List.

		List<Integer> result2 = Stream.of(l1, l2).flatMap(list -> list.stream()).sorted().toList(); // use toList to change the stream to list
		
		result1.forEach(a->System.out.print(a+" "));
		System.out.println();
		result2.forEach(b->System.out.print(b+" "));

	}
}
