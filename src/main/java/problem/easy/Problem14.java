package problem.easy;

import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;

public class Problem14 {

    /**
     * Map에서 길이가 3 이상인 키만 필터링하여 새 Map을 생성합니다.
     *
     * @param map 원본 Map
     * @return 길이가 3 이상인 키를 포함하는 새 Map
     */
    public static Map<String, String> filterKeys(Map<String, String> map) {
        return map.entrySet()
                .stream()
                .filter(
                        entry -> entry.getKey() != null && entry.getKey().length() >= 3 // TODO if 문을 별도로 사용할 필요가 없네?
                )
                .collect(Collectors.toMap(
                        Map.Entry::getKey, // key 생성 방법
                        Map.Entry::getValue, // value 생성 방법
                        (oldValue, newValue) -> oldValue, // key 충돌 시 처리 방법 (key가 중복되면 새 값은 버리고 기존 값은 유지)
                        Collections::emptyMap // 어떤 Map 구현체를 만들지 (ex. HashMap, LinkedHashMap, TreeMap, .. )
                ));
    }
}
