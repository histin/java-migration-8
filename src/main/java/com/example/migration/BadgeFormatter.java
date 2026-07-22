package com.example.migration;

// 시연용 커밋 예제 1 (Java 21 → 8 다운그레이드, 2026-07-09)
// 예상 탐지: downgrade_A1(var), downgrade_A2(텍스트 블록), downgrade_A7(.formatted())
// 예상 라우팅: Tier A → 경량 모델 (전부 Tier A 패턴)
// 근거: A1/A2는 SC-001 e2e 실측(2026-07-06), A7은 TagRouter 재트리거 실측(2026-07-08)과 동일 구문.
public class BadgeFormatter {

    public String badgeLine(String name, int level) {
        var label = "LV-" + level;
        return "[%s] %s".formatted(label, name);
    }

    public String badgeCard(String name, int level) {
        return """
Badge
-----
Name:  %s
Level: %d
""".formatted(name, level);
    }
}
