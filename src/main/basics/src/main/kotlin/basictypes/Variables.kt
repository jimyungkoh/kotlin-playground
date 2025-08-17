package basictypes

/**
 * Kotlin 변수 기초
 * 
 * Kotlin에서는 두 가지 방법으로 변수를 선언할 수 있습니다:
 * - val: 읽기 전용 변수 (한 번 할당하면 변경 불가)
 * - var: 변경 가능한 변수 (재할당 가능)
 * 
 * 권장사항: 기본적으로 val을 사용하고, 정말 필요한 경우에만 var를 사용하세요.
 */

// 읽기 전용 변수들 - 한 번 설정하면 변경할 수 없음
val popcorn = 5    // 팝콘 5박스
val hotdog = 7     // 핫도그 7개

// 변경 가능한 변수 - 값을 재할당할 수 있음
var customers = 10 // 대기열의 손님 수

fun main() {
    // customers는 var로 선언되었으므로 값을 변경할 수 있습니다
    // 일부 손님이 대기열을 떠났다고 가정
    customers = 8
    
    println(customers) // 출력: 8
    
    // 참고: 최상위 레벨에 선언된 변수들은 프로그램 어디서든 접근 가능합니다
}


