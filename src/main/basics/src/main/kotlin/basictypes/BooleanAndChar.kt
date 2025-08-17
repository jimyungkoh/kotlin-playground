package basictypes

/**
 * Kotlin Boolean과 Character 타입 학습
 * 
 * Boolean 타입:
 * - true 또는 false 값만 가질 수 있음
 * - 논리 연산에 사용됨
 * - 조건문과 반복문에서 핵심적인 역할
 * 
 * Character 타입:
 * - 단일 16비트 유니코드 문자를 나타냄
 * - 작은따옴표('')로 표현
 * - 이스케이프 시퀀스 지원
 * - 유니코드 문자 지원
 */

// Boolean 타입 선언 예제
val isKotlinFun: Boolean = true
val isTaskCompleted: Boolean = false

// TODO: Boolean 타입 변수들을 선언하세요:
// - 학생인지 여부 (isStudent)
// - 성인인지 여부 (isAdult)  
// - 온라인 상태인지 여부 (isOnline)

// Character 타입 선언 예제
val firstLetter: Char = 'K'
val grade: Char = 'A'

// TODO: Character 타입 변수들을 선언하세요:
// - 당신 이름의 첫 글자
// - 선호하는 혈액형 (A, B, O, AB 중 하나)
// - 화폐 기호 (예: '$', '₩', '€' 등)

// 이스케이프 시퀀스를 사용한 특수 문자
val newline: Char = '\n'        // 줄바꿈
val tab: Char = '\t'            // 탭
val backslash: Char = '\\'      // 백슬래시
val singleQuote: Char = '\''    // 작은따옴표
val doubleQuote: Char = '\"'    // 큰따옴표

// TODO: 다음 이스케이프 시퀀스들을 사용해서 변수를 선언하세요:
// - 캐리지 리턴 ('\r')
// - 벨 소리 ('\u0007' 또는 유니코드 사용)
// - 백스페이스 ('\b')

// 유니코드 문자 사용
val heartSymbol: Char = '\u2764'    // ❤
val koreanChar: Char = '한'         // 한글 문자
val emojiChar: Char = '\uD83D'      // 이모지 (서로게이트 쌍의 일부)

// TODO: 유니코드를 사용해서 다음 문자들을 선언하세요:
// - 저작권 기호 (©, \u00A9)
// - 원 기호 (₩, \u20A9)
// - 스마일 이모지 (☺, \u263A)

fun main() {
    println("=== Boolean 타입 예제 ===")
    println("Kotlin이 재미있나요? $isKotlinFun")
    println("작업이 완료되었나요? $isTaskCompleted")
    
    // TODO: 위에서 선언한 Boolean 변수들을 출력하세요
    
    println("\n=== Boolean 논리 연산 ===")
    val a = true
    val b = false
    
    println("a AND b: ${a && b}")       // 논리곱
    println("a OR b: ${a || b}")        // 논리합  
    println("NOT a: ${!a}")             // 논리부정
    println("a XOR b: ${a xor b}")      // 배타적 논리합
    
    // TODO: 다음 논리 연산들을 수행하고 결과를 출력하세요:
    // 1. (true && false) || true
    // 2. !(false || true)
    // 3. true && (false || true)
    
    println("\n=== Character 타입 예제 ===")
    println("첫 번째 문자: $firstLetter")
    println("성적: $grade")
    
    // TODO: 위에서 선언한 Character 변수들을 출력하세요
    
    println("\n=== 이스케이프 시퀀스 예제 ===")
    println("줄바꿈 전${newline}줄바꿈 후")
    println("탭${tab}문자")
    println("백슬래시: $backslash")
    println("따옴표: $singleQuote$doubleQuote")
    
    // TODO: 위에서 선언한 이스케이프 시퀀스 변수들을 출력하세요
    
    println("\n=== 유니코드 문자 예제 ===")
    println("하트 기호: $heartSymbol")
    println("한글 문자: $koreanChar")
    
    // TODO: 위에서 선언한 유니코드 변수들을 출력하세요
    
    println("\n=== Character 연산 및 함수 ===")
    val letter = 'A'
    
    println("문자: $letter")
    println("ASCII/Unicode 코드: ${letter.code}")          // 문자의 코드값
    println("소문자로 변환: ${letter.lowercaseChar()}")      // 소문자 변환
    println("숫자인가요? ${letter.isDigit()}")              // 숫자 여부
    println("문자인가요? ${letter.isLetter()}")             // 문자 여부
    println("대문자인가요? ${letter.isUpperCase()}")         // 대문자 여부
    println("공백인가요? ${' '.isWhitespace()}")            // 공백 여부
    
    // TODO: 다음 Character 함수들을 사용해보세요:
    // 1. 숫자 문자 '5'에 대해 isDigit() 확인
    // 2. 소문자 'z'를 대문자로 변환 (uppercaseChar())
    // 3. 특수문자 '@'에 대해 isLetterOrDigit() 확인
    
    println("\n=== Boolean과 Character를 활용한 조건문 ===")
    val userAge = 25
    val isAdult = userAge >= 18
    val accessLevel = 'A'
    
    println("나이: $userAge")
    println("성인인가요? $isAdult")
    
    if (isAdult && accessLevel == 'A') {
        println("모든 기능에 접근할 수 있습니다.")
    } else if (isAdult && accessLevel in 'B'..'Z') {
        println("제한된 기능에 접근할 수 있습니다.")
    } else {
        println("접근이 제한됩니다.")
    }
    
    // TODO: Boolean과 Character를 조합한 조건문을 만들어보세요:
    // - 학생 여부와 성적(A~F)을 확인해서 장학금 지급 여부 결정
    // - 온라인 상태와 사용자 등급을 확인해서 서비스 이용 가능 여부 결정
    
    println("\n=== Character 범위와 비교 ===")
    val testGrade = 'B'
    
    println("성적: $testGrade")
    println("A학점인가요? ${testGrade == 'A'}")
    println("B학점 이상인가요? ${testGrade <= 'B'}")
    println("C학점 이하인가요? ${testGrade >= 'C'}")
    println("A~C 학점 범위인가요? ${testGrade in 'A'..'C'}")
    
    // TODO: Character 범위를 사용한 다른 예제를 만들어보세요:
    // - 알파벳 대문자 범위 확인
    // - 숫자 문자 범위 확인
    // - 소문자 범위 확인
}

/**
 * 연습 문제 해답 가이드:
 * 
 * 1. Boolean 논리 연산:
 *    - &&: 논리곱 (AND) - 둘 다 true일 때만 true
 *    - ||: 논리합 (OR) - 하나라도 true면 true  
 *    - !: 논리부정 (NOT) - true면 false, false면 true
 *    - xor: 배타적 논리합 - 둘이 다를 때만 true
 * 
 * 2. Character 이스케이프 시퀀스:
 *    - \n: 줄바꿈, \t: 탭, \\: 백슬래시
 *    - \': 작은따옴표, \": 큰따옴표
 *    - \uXXXX: 유니코드 문자 (XXXX는 16진수)
 * 
 * 3. Character 유용한 함수들:
 *    - isDigit(): 숫자인지 확인
 *    - isLetter(): 문자인지 확인  
 *    - isLetterOrDigit(): 문자 또는 숫자인지 확인
 *    - isWhitespace(): 공백인지 확인
 *    - uppercaseChar() / lowercaseChar(): 대소문자 변환
 * 
 * 4. Character 범위 사용:
 *    - 'A'..'Z': 대문자 알파벳 범위
 *    - '0'..'9': 숫자 문자 범위
 *    - in 연산자로 범위 포함 여부 확인
 */