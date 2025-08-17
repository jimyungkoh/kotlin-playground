package basictypes

/**
 * Kotlin String 타입 학습
 * 
 * String 타입 특징:
 * - 불변(immutable) 객체: 한 번 생성되면 내용을 변경할 수 없음
 * - 큰따옴표("")로 표현
 * - 문자열 템플릿(String Template) 지원
 * - 다중 라인 문자열 지원
 * - 다양한 문자열 조작 함수 제공
 */

// 기본 문자열 선언
val greeting: String = "안녕하세요!"
val language: String = "Kotlin"

// TODO: String 타입 변수들을 선언하세요:
// - 당신의 이름 (name)
// - 좋아하는 프로그래밍 언어 (favoriteLanguage)  
// - 오늘의 기분 (todayMood)

// 문자열 템플릿 (String Template) 사용
val userName = "개발자"
val userAge = 25

val introduction = "안녕하세요! 저는 $userName, 나이는 ${userAge}세입니다."
val calculation = "10 + 20 = ${10 + 20}"

// TODO: 문자열 템플릿을 사용해서 다음 문자열들을 만들어보세요:
// - 자기소개 문자열 (이름과 나이 포함)
// - 간단한 수학 계산 결과 포함 문자열  
// - 현재 시간 정보 포함 문자열 (System.currentTimeMillis() 사용)

// 다중 라인 문자열 (Raw String)
val multiLineText = """
    첫 번째 줄
    두 번째 줄
    세 번째 줄
""".trimIndent()

val poem = """
    |장미는 빨갛고
    |제비꽃은 파랗다
    |Kotlin은 훌륭하고
    |당신도 그렇다!
""".trimMargin()

// TODO: 다중 라인 문자열을 사용해서 다음을 만들어보세요:
// - 간단한 시나 명언
// - 프로그램 사용법 안내 메시지
// - ASCII 아트 (간단한 그림)

// 이스케이프 시퀀스를 포함한 문자열
val pathExample = "C:\\Users\\Developer\\Documents"
val quotedText = "그는 \"안녕하세요!\"라고 말했습니다."
val specialChars = "줄바꿈:\n탭:\t끝"

// TODO: 이스케이프 시퀀스를 사용한 문자열들을 만들어보세요:
// - 파일 경로 (Windows 스타일)
// - 인용문이 포함된 문장
// - 특수 문자들이 포함된 텍스트

fun main() {
    println("=== 기본 문자열 예제 ===")
    println(greeting)
    println("사용 언어: $language")
    
    // TODO: 위에서 선언한 String 변수들을 출력하세요
    
    println("\n=== 문자열 템플릿 예제 ===")
    println(introduction)
    println(calculation)
    
    // TODO: 위에서 만든 문자열 템플릿들을 출력하세요
    
    println("\n=== 다중 라인 문자열 예제 ===")
    println("trimIndent() 사용:")
    println(multiLineText)
    
    println("trimMargin() 사용:")
    println(poem)
    
    // TODO: 위에서 만든 다중 라인 문자열들을 출력하세요
    
    println("\n=== 이스케이프 시퀀스 예제 ===")
    println("파일 경로: $pathExample")
    println(quotedText)
    println(specialChars)
    
    // TODO: 위에서 만든 이스케이프 시퀀스 문자열들을 출력하세요
    
    println("\n=== 문자열 기본 속성 ===")
    val sample = "Hello, Kotlin!"
    
    println("문자열: \"$sample\"")
    println("길이: ${sample.length}")
    println("첫 번째 문자: ${sample[0]}")
    println("마지막 문자: ${sample[sample.length - 1]}")
    println("비어있나요? ${sample.isEmpty()}")
    println("비어있지 않나요? ${sample.isNotEmpty()}")
    
    // TODO: 다른 문자열에 대해 기본 속성들을 확인해보세요
    
    println("\n=== 문자열 조작 함수들 ===")
    val text = "  Kotlin Programming  "
    
    println("원본: \"$text\"")
    println("대문자: ${text.uppercase()}")
    println("소문자: ${text.lowercase()}")
    println("공백 제거: \"${text.trim()}\"")
    println("앞쪽 공백 제거: \"${text.trimStart()}\"")
    println("뒤쪽 공백 제거: \"${text.trimEnd()}\"")
    
    // TODO: 다음 문자열 조작 함수들을 사용해보세요:
    // - replace(): 문자열 교체
    // - substring(): 부분 문자열 추출  
    // - split(): 문자열 분리
    
    println("\n=== 문자열 검색 및 확인 ===")
    val sentence = "Kotlin은 정말 멋진 언어입니다!"
    
    println("문장: $sentence")
    println("'Kotlin' 포함? ${sentence.contains("Kotlin")}")
    println("'Java' 포함? ${sentence.contains("Java")}")
    println("'Kotlin'으로 시작? ${sentence.startsWith("Kotlin")}")
    println("'!'로 끝남? ${sentence.endsWith("!")}")
    println("'멋진' 위치: ${sentence.indexOf("멋진")}")
    
    // TODO: 다른 문자열에 대해 검색 및 확인 함수들을 사용해보세요
    
    println("\n=== 문자열 비교 ===")
    val str1 = "kotlin"
    val str2 = "Kotlin"
    val str3 = "kotlin"
    
    println("\"$str1\" == \"$str2\": ${str1 == str2}")                    // 대소문자 구분
    println("\"$str1\" == \"$str3\": ${str1 == str3}")                    // 완전 일치
    println("\"$str1\".equals(\"$str2\", true): ${str1.equals(str2, ignoreCase = true)}")  // 대소문자 무시
    
    // TODO: 다른 문자열들에 대해 비교를 수행해보세요
    
    println("\n=== 문자열과 숫자 변환 ===")
    val numberString = "42"
    val floatString = "3.14"
    val invalidString = "abc"
    
    println("문자열을 정수로: ${numberString.toInt()}")
    println("문자열을 실수로: ${floatString.toDouble()}")
    
    // 안전한 변환 (실패 시 null 반환)
    println("안전한 정수 변환: ${numberString.toIntOrNull()}")
    println("잘못된 문자열 변환: ${invalidString.toIntOrNull()}")
    
    // 숫자를 문자열로
    val number = 123
    val float = 45.67
    println("정수를 문자열로: ${number.toString()}")
    println("실수를 문자열로: ${float.toString()}")
    
    // TODO: 다른 타입 변환들을 시도해보세요:
    // - Boolean 문자열을 Boolean으로 변환
    // - 숫자를 다른 진법 문자열로 변환
    
    println("\n=== 문자열 반복과 연결 ===")
    val base = "Kotlin"
    val repeated = base.repeat(3)
    val connected = base + " is " + "awesome!"
    
    println("반복: $repeated")
    println("연결: $connected")
    
    // StringBuilder 사용 (성능이 중요한 경우)
    val builder = StringBuilder()
    builder.append("Hello")
    builder.append(" ")
    builder.append("World")
    builder.append("!")
    println("StringBuilder: ${builder.toString()}")
    
    // TODO: StringBuilder를 사용해서 반복문으로 문자열을 구성해보세요
    
    println("\n=== 정규표현식과 패턴 매칭 ===")
    val email = "user@example.com"
    val phone = "010-1234-5678"
    
    // 간단한 패턴 확인
    val emailPattern = Regex("[a-zA-Z0-9]+@[a-zA-Z0-9]+\\.[a-zA-Z]+")
    val phonePattern = Regex("\\d{3}-\\d{4}-\\d{4}")
    
    println("이메일 유효성: ${emailPattern.matches(email)}")
    println("전화번호 유효성: ${phonePattern.matches(phone)}")
    
    // TODO: 다른 패턴들을 만들어서 검증해보세요:
    // - 한국 우편번호 패턴 (5자리 숫자)
    // - 영문자와 숫자만 포함하는 패스워드 패턴
    
    println("\n=== 문자열 실습 문제 ===")
    // TODO: 다음 실습 문제들을 해결해보세요:
    
    // 1. 주어진 문자열에서 모음(a, e, i, o, u)의 개수 세기
    val testString = "Hello, Kotlin Programming!"
    // 힌트: 문자열을 순회하면서 각 문자가 모음인지 확인
    
    // 2. 문자열을 거꾸로 뒤집기  
    val originalString = "Kotlin"
    // 힌트: reversed() 함수 사용 또는 반복문 활용
    
    // 3. 문자열에서 가장 자주 나타나는 문자 찾기
    val frequencyTest = "programming"
    // 힌트: 각 문자의 출현 횟수를 세고 최대값 찾기
    
    // 4. 카멜 케이스를 스네이크 케이스로 변환
    val camelCase = "thisIsCamelCase"
    // 힌트: 대문자 앞에 언더스코어 추가하고 소문자로 변환
    
    // 5. 팰린드롬(회문) 확인
    val palindromeTest = "level"
    // 힌트: 문자열과 뒤집은 문자열이 같은지 확인
}

/**
 * 연습 문제 해답 가이드:
 * 
 * 1. 문자열 템플릿 사용:
 *    - $변수명: 간단한 변수 참조
 *    - ${표현식}: 복잡한 표현식이나 함수 호출
 * 
 * 2. 다중 라인 문자열:
 *    - """: Raw String 시작/끝
 *    - trimIndent(): 공통 들여쓰기 제거
 *    - trimMargin(): 지정된 마진 문자(기본 |) 제거
 * 
 * 3. 유용한 String 함수들:
 *    - contains(), startsWith(), endsWith(): 패턴 확인
 *    - replace(), substring(), split(): 문자열 조작
 *    - toIntOrNull(), toBooleanStrictOrNull(): 안전한 타입 변환
 * 
 * 4. 성능 고려사항:
 *    - 많은 문자열 연결 시 StringBuilder 사용
 *    - 불변 특성으로 인한 메모리 사용량 주의
 * 
 * 5. 정규표현식 활용:
 *    - Regex 클래스로 복잡한 패턴 매칭
 *    - matches(), find(), replace() 등 다양한 함수
 */