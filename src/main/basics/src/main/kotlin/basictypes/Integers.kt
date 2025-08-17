package basictypes

/**
 * Kotlin 정수 타입 학습
 *
 * Kotlin에서 제공하는 정수 타입들:
 *
 * 기본 정수 타입 (Signed Integers):
 * - Byte: 8비트 (-128 ~ 127)
 * - Short: 16비트 (-32,768 ~ 32,767)
 * - Int: 32비트 (-2,147,483,648 ~ 2,147,483,647)
 * - Long: 64비트 (-9,223,372,036,854,775,808 ~ 9,223,372,036,854,775,807)
 *
 * 부호 없는 정수 타입 (Unsigned Integers):
 * - UByte: 8비트 (0 ~ 255)
 * - UShort: 16비트 (0 ~ 65,535)
 * - UInt: 32비트 (0 ~ 4,294,967,295)
 * - ULong: 64비트 (0 ~ 18,446,744,073,709,551,615)
 */

// 기본 정수 타입 선언 예제
val byteExample: Byte = 127
val shortExample: Short = 32000

// TODO(완료): Int 타입 변수를 선언하고 현재 연도를 저장하세요
val currentYear: Int = 2025;

// TODO(완료): Long 타입 변수를 선언하고 큰 숫자를 저장하세요 (Long 리터럴은 L 접미사 사용)
val bigNumber: Long = 400_000_000_000_000_000L;

// 부호 없는 정수 타입 선언 예제
val uByteExample: UByte = 255u
val uShortExample: UShort = 65535u

// TODO(완료): UInt 타입 변수를 선언하고 점수를 저장하세요 (u 접미사 사용)
val score: UInt = 200_000_000u

// TODO(완료): ULong 타입 변수를 선언하고 매우 큰 양수를 저장하세요 (uL 접미사 사용)
val veryBigNumber: ULong =  500_00_000_000uL

// 타입 추론을 사용한 정수 선언
val inferredInt = 42        // Kotlin이 자동으로 Int로 추론
val inferredLong = 42L      // L 접미사로 Long 타입 지정
val inferredUInt = 42u      // u 접미사로 UInt 타입 지정

// TODO(완료): 타입 추론을 사용해서 다음 변수들을 선언하세요:
// - 나이를 저장하는 변수 (정수)
// - 인구수를 저장하는 변수 (큰 숫자, Long)
// - 게임 점수를 저장하는 변수 (부호 없는 정수)
val myAge = 30
val worldPopulation = 9_000_000_000L
val gameScore = 42u

// 숫자 리터럴에서 언더스코어 사용 (가독성 향상)
val oneMillion = 1_000_000
val creditCardNumber = 1234_5678_9012_3456L
val socialSecurityNumber = 999_99_9999L

// TODO(완료): 언더스코어를 사용해서 다음 숫자들을 선언하세요:
// - 십만 (100,000)
// - 십억 (1,000,000,000)
// - 16진수 0xFF_EC_DE_5E

val thousand = 100_000
val billion = 1_000_000_000
val hexValue = 0xFF_EC_DE_5EL

fun main() {
    println("=== 기본 정수 타입 예제 ===")
    println("Byte 예제: $byteExample")
    println("Short 예제: $shortExample")

    // TODO(완료): 위에서 선언한 Int와 Long 변수들을 출력하세요
    println("$currentYear $bigNumber");

    println("\n=== 부호 없는 정수 타입 예제 ===")
    println("UByte 예제: $uByteExample")
    println("UShort 예제: $uShortExample")

    // TODO(완료): 위에서 선언한 UInt와 ULong 변수들을 출력하세요

    println("\n=== 타입 추론 예제 ===")
    println("추론된 Int: $inferredInt")
    println("추론된 Long: $inferredLong")
    println("추론된 UInt: $inferredUInt")

    // TODO(완료): 타입 추론으로 선언한 변수들을 출력하세요

    println("\n=== 언더스코어 사용 예제 ===")
    println("백만: $oneMillion")
    println("신용카드 번호: $creditCardNumber")

    // TODO(완료): 언더스코어로 선언한 변수들을 출력하세요

    println("\n=== 연습 문제 ===")
    // TODO(완료): 다음 계산을 수행하고 결과를 출력하세요:
    // 1. 두 Int 값의 합
    println(1+5);
    // 2. Long 값에서 Int 값을 뺀 결과
    println("2. Long 값에서 Int 값을 뺀 결과 \n" +
            "${ 100_000_000_000L - 1 }");
    // 3. UInt 값들의 곱셈
    println("3. UInt 값들의 곱셈 \n ${1_000_000u* 1_000u}")
    println("\n=== 타입 변환 예제 ===")
    val intValue = 100

    // 명시적 타입 변환 (Kotlin에서는 자동 타입 변환이 없음)
    val longFromInt: Long = intValue.toLong()
    val shortFromInt: Short = intValue.toShort()

    println("Int to Long: $longFromInt")
    println("Int to Short: $shortFromInt")

    // TODO(완료): 다음 타입 변환을 수행하세요:
    // 1. Long 값을 Int로 변환 (주의: 값이 범위를 벗어날 수 있음)
    println("// 1. Long 값을 Int로 변환 (주의: 값이 범위를 벗어날 수 있음)\n" +
            "${1_000_000_000L.toInt()}")
    // 2. Int 값을 UInt로 변환
    println("// 2. Int 값을 UInt로 변환\n" +
            "${intValue.toUInt()}")
    // 3. UInt 값을 Int로 변환
    println("3. UInt 값을 Int로 변환\n" +
            "${1_000_000_000u.toInt()}")
}

/**
 * 연습 문제 해답 가이드:
 *
 * 1. 각 TODO(완료) 주석을 해결하면서 정수 타입에 대한 이해를 높이세요.
 *
 * 2. 타입 안전성: Kotlin은 암시적 타입 변환을 허용하지 않으므로
 *    명시적으로 .toXxx() 메서드를 사용해야 합니다.
 *
 * 3. 범위 주의: 큰 타입에서 작은 타입으로 변환할 때
 *    데이터 손실이 발생할 수 있습니다.
 *
 * 4. 부호 없는 타입: u 접미사를 사용하며, 음수 값을 가질 수 없습니다.
 */