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
		
//		result1.forEach(a->System.out.print(a+" "));
//		System.out.println();
//		result2.forEach(b->System.out.print(b+" "));

		List<String> words=List.of("Hello","Java");
		List<String> characters=words.stream().flatMap(word->Arrays.stream(word.split(""))).collect(Collectors.toList());
//		characters.forEach(System.out::print);
//		System.out.println(characters);
		
		List<List<Integer>> num=Arrays.asList(
				Arrays.asList(1,2,3),
				Arrays.asList(7,6,5),
				Arrays.asList(4,8,9)
				);
		
		List<Integer> ans=num.stream().flatMap(list->list.stream())
				.sorted()
				.collect(Collectors.toList());
		ans.forEach(e->System.out.printf(e+" "));
	}
}
