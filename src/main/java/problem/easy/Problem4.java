package problem.easy;

import java.util.List;
import java.util.OptionalInt;

// TODO Returns the value of this Integer as an int.
public class Problem4 {

    /**
     * 주어진 정수 리스트에서 최대값을 반환합니다.
     * 최소값을 찾는 것도 비슷한 방법으로 할 수 있습니다.
     *
     * @param numbers 원본 정수 리스트
     * @return 리스트의 최대값
     */
    public static OptionalInt findMax(List<Integer> numbers) {
        return numbers.stream()
                .mapToInt(Integer::intValue) // 한 번만 언박싱, 이후 모든 연산이 primitive int 로 수행
                .max();
    }
}