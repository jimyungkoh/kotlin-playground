package basictypes

/**
 * Kotlin 부동 소수점 타입 학습
 * 
 * Kotlin에서 제공하는 부동 소수점 타입들:
 * 
 * Float: 32비트 IEEE 754 단정밀도
 * - 유효 자릿수: 약 6-7자리
 * - 범위: 약 1.4E-45 ~ 3.4028235E38
 * - 접미사: f 또는 F
 * 
 * Double: 64비트 IEEE 754 배정밀도 (기본값)
 * - 유효 자릿수: 약 15-16자리  
 * - 범위: 약 4.9E-324 ~ 1.7976931348623157E308
 * - 접미사: 없음 (기본값)
 */

// Float 타입 선언 예제
val floatExample: Float = 24.5f
val temperatureCelsius: Float = 36.6f

// TODO: Float 타입 변수를 선언하세요:
// - 원주율 PI (3.14159f)
// - 환율 (예: 1300.50f)

// Double 타입 선언 예제 (기본값)
val doubleExample: Double = 19.99
val scientificNotation = 1.23e10  // 과학적 표기법: 1.23 × 10^10

// TODO: Double 타입 변수를 선언하세요:
// - 정밀한 원주율 (3.141592653589793)
// - 광속 (299792458.0 m/s)
// - 과학적 표기법을 사용한 아보가드로 수 (6.022e23)

// 타입 추론을 사용한 부동 소수점 선언
val inferredDouble = 42.0       // Kotlin이 자동으로 Double로 추론
val inferredFloat = 42.0f       // f 접미사로 Float 타입 지정

// TODO: 타입 추론을 사용해서 다음 변수들을 선언하세요:
// - 키(height) - Double 타입으로
// - 몸무게(weight) - Float 타입으로  
// - BMI 지수 - Double 타입으로

// 특별한 부동 소수점 값들
val positiveInfinity = Double.POSITIVE_INFINITY
val negativeInfinity = Double.NEGATIVE_INFINITY
val notANumber = Double.NaN

// TODO: Float 타입의 특별한 값들을 선언하세요:
// - Float.POSITIVE_INFINITY
// - Float.NEGATIVE_INFINITY
// - Float.NaN

fun main() {
    println("=== Float 타입 예제 ===")
    println("Float 예제: $floatExample")
    println("온도 (℃): $temperatureCelsius")
    
    // TODO: 위에서 선언한 Float 변수들을 출력하세요
    
    println("\n=== Double 타입 예제 ===")
    println("Double 예제: $doubleExample")
    println("과학적 표기법: $scientificNotation")
    
    // TODO: 위에서 선언한 Double 변수들을 출력하세요
    
    println("\n=== 타입 추론 예제 ===")
    println("추론된 Double: $inferredDouble")
    println("추론된 Float: $inferredFloat")
    
    // TODO: 타입 추론으로 선언한 변수들을 출력하세요
    
    println("\n=== 특별한 값들 ===")
    println("양의 무한대: $positiveInfinity")
    println("음의 무한대: $negativeInfinity")
    println("NaN (Not a Number): $notANumber")
    
    // TODO: Float 타입의 특별한 값들을 출력하세요
    
    println("\n=== 연산 예제 ===")
    val a = 10.5
    val b = 3.2f
    
    // Float와 Double 연산 시 Double로 승격
    val result = a + b  // Double 타입이 됨
    println("Double + Float = $result (타입: ${result::class.simpleName})")
    
    // TODO: 다음 연산을 수행하고 결과를 출력하세요:
    // 1. 두 Float 값의 나눗셈
    // 2. Double 값의 제곱근 (kotlin.math.sqrt 사용)
    // 3. Float 값의 절댓값 (kotlin.math.abs 사용)
    
    println("\n=== 정밀도 비교 ===")
    val floatPi = 3.141592653589793f
    val doublePi = 3.141592653589793
    
    println("Float PI:  $floatPi")
    println("Double PI: $doublePi")
    println("정밀도 차이를 확인해보세요!")
    
    // TODO: 큰 숫자에서 Float와 Double의 정밀도 차이를 비교해보세요
    // 힌트: 매우 큰 숫자에 작은 숫자를 더해보세요
    
    println("\n=== 타입 변환 예제 ===")
    val doubleValue = 42.75
    val floatFromDouble = doubleValue.toFloat()
    val intFromDouble = doubleValue.toInt()  // 소수점 버림
    
    println("Double to Float: $doubleValue -> $floatFromDouble")
    println("Double to Int: $doubleValue -> $intFromDouble")
    
    // TODO: 다음 타입 변환을 수행하세요:
    // 1. Float 값을 Double로 변환
    // 2. Double 값을 Long으로 변환
    // 3. 음수 Float를 Int로 변환해서 어떻게 되는지 확인
    
    println("\n=== 부동 소수점 비교 주의사항 ===")
    val x = 0.1 + 0.2
    val y = 0.3
    
    println("0.1 + 0.2 = $x")
    println("0.3 = $y")
    println("같은가요? ${x == y}")  // false일 수 있음!
    
    // 올바른 부동 소수점 비교 방법
    val epsilon = 1e-10
    val isEqual = kotlin.math.abs(x - y) < epsilon
    println("올바른 비교 결과: $isEqual")
    
    // TODO: 부동 소수점 연산의 정밀도 문제를 다른 예제로 확인해보세요
    // 힌트: 0.1을 10번 더하기 vs 1.0과 비교
}

/**
 * 연습 문제 해답 가이드:
 * 
 * 1. Float vs Double 선택 기준:
 *    - 메모리 절약이 중요하고 정밀도가 덜 중요한 경우: Float
 *    - 높은 정밀도가 필요한 경우: Double (기본 선택)
 * 
 * 2. 부동 소수점 비교 주의사항:
 *    - 직접 == 비교는 피하세요
 *    - 허용 오차(epsilon)를 사용한 비교 권장
 * 
 * 3. 특별한 값들 활용:
 *    - Infinity: 오버플로우 감지
 *    - NaN: 잘못된 연산 결과 감지
 * 
 * 4. 타입 변환 시 주의사항:
 *    - Double에서 Float로: 정밀도 손실 가능
 *    - 부동 소수점에서 정수로: 소수점 버림
 */