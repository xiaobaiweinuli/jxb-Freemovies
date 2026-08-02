package com.noah.adn.baidu;

import com.baidu.mobads.sdk.api.ExpressInterstitialAd;
import com.baidu.mobads.sdk.api.RewardVideoAd;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class a {

    /* compiled from: ProGuard */
    /* renamed from: com.noah.adn.baidu.a$a, reason: collision with other inner class name */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class C0000a implements g {
        public final ExpressInterstitialAd a;

        public C0000a(ExpressInterstitialAd expressInterstitialAd) {
            this.a = expressInterstitialAd;
        }

        @Override // com.noah.adn.baidu.g
        public Object a() {
            return this.a;
        }

        @Override // com.noah.adn.baidu.g
        public String[] b() {
            return BaiduAdHelper.d;
        }

        @Override // com.noah.adn.baidu.g
        public String getECPMLevel() {
            return this.a.getECPMLevel();
        }

        @Override // com.noah.adn.baidu.g
        public void show() {
            this.a.show();
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class b implements g {
        public final RewardVideoAd a;

        public b(RewardVideoAd rewardVideoAd) {
            this.a = rewardVideoAd;
        }

        @Override // com.noah.adn.baidu.g
        public Object a() {
            return this.a;
        }

        @Override // com.noah.adn.baidu.g
        public String[] b() {
            return BaiduAdHelper.b;
        }

        @Override // com.noah.adn.baidu.g
        public String getECPMLevel() {
            return this.a.getECPMLevel();
        }

        @Override // com.noah.adn.baidu.g
        public void show() {
            this.a.show();
        }
    }
}
