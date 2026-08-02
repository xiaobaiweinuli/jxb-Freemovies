package com.noah.adn.tanx.nativereward;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.alimm.tanx.core.ad.ad.feed.ITanxFeedAd;
import com.alimm.tanx.core.ad.view.TanxAdView;
import com.noah.adn.huichuan.utils.f;
import com.noah.adn.huichuan.view.rewardvideo.e;
import com.noah.adn.huichuan.view.rewardvideo.j;
import com.noah.api.IDownloadConfirmListener;
import com.noah.baseutil.F;
import com.noah.sdk.util.d;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class b implements j {
    public final AtomicBoolean a = new AtomicBoolean(false);
    public e b;
    public final com.noah.adn.tanx.nativereward.a c;
    public com.noah.adn.huichuan.view.a<b> d;
    public final ITanxFeedAd e;
    public final int f;
    public boolean g;
    public boolean h;
    public com.noah.adn.huichuan.data.b i;

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a extends e {
        public final /* synthetic */ TanxAdView o;

        public a(TanxAdView tanxAdView) {
            this.o = tanxAdView;
        }

        public void a(Activity activity, View view) {
            this.o.addView(view);
            super.a(activity, this.o);
        }
    }

    public b(com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar, ITanxFeedAd iTanxFeedAd, int i) {
        this.e = iTanxFeedAd;
        this.c = new com.noah.adn.tanx.nativereward.a(cVar, aVar);
        this.f = i;
    }

    public boolean A() {
        return F.c(this.e.getBidInfo().getClickBean().getClickThroughUrl());
    }

    public boolean B() {
        return true;
    }

    public boolean C() {
        return F.c(this.e.getBidInfo().getCreativeVideoPath());
    }

    public String D() {
        return "";
    }

    public String E() {
        return "";
    }

    public String F() {
        return null;
    }

    public String G() {
        return "";
    }

    public boolean H() {
        return F.c(this.e.getBidInfo().getDeepLinkUrl());
    }

    public int I() {
        return 0;
    }

    public int J() {
        return this.f;
    }

    public ITanxFeedAd K() {
        return this.e;
    }

    public void a(com.noah.adn.huichuan.view.a<b> aVar) {
        this.d = aVar;
    }

    public JSONObject b() {
        return null;
    }

    public String c() {
        return "";
    }

    public boolean d() {
        return false;
    }

    public boolean e() {
        return false;
    }

    public String f() {
        return "noah_tanx_ad_logo";
    }

    public boolean g() {
        return false;
    }

    public String getAccountId() {
        return "";
    }

    public String getAdDspId() {
        return "";
    }

    public String getAdId() {
        return this.e.getBidInfo().getCreativeId();
    }

    public int getAdSourceType() {
        return 0;
    }

    public String getAppName() {
        return "";
    }

    public String getDesc() {
        return "";
    }

    public String getDeveloper() {
        return "";
    }

    public String getImgUrl() {
        return this.e.getBidInfo().getCreativeItem().getImageUrl();
    }

    public int getIncentiveTaskConvertType() {
        return 0;
    }

    public int getIncentiveTaskSugTime() {
        return 0;
    }

    public int getIncentiveTaskType() {
        return 0;
    }

    public String getIncentiveTemplateId() {
        return "";
    }

    public String getLandingPageUrl() {
        return this.e.getBidInfo().getClickBean().getClickThroughUrl();
    }

    public String getOtherSrcAdId() {
        return "";
    }

    public String getPackageName() {
        return "";
    }

    public String getReturnPromptText() {
        return "";
    }

    public int getRewardMomentType() {
        return 1;
    }

    public int getRewardPauseTime() {
        return 0;
    }

    public String getRewardTaskText() {
        return null;
    }

    public String getSearchId() {
        return "";
    }

    public String getSource() {
        return this.e.getBidInfo().getCreativeItem().getAdvName();
    }

    public String getTargetUrl() {
        return "";
    }

    public String getTitle() {
        return this.e.getBidInfo().getCreativeItem().getTitle();
    }

    public String getVersionName() {
        return "";
    }

    public long getVideoDuration() {
        if (!this.c.p()) {
            if (this.c.x() != null) {
                return this.c.x().q();
            }
            if (this.c.q() != null) {
                return this.c.q().b(this.c.getSlotKey(), "noah_hc_rewardtime", 45) * 1000;
            }
        }
        return 0L;
    }

    public String h() {
        return this.e.getBidInfo().getCreativeVideoPath();
    }

    public String i() {
        return "";
    }

    public String j() {
        return null;
    }

    public String k() {
        return "";
    }

    public String l() {
        return "";
    }

    public String m() {
        return "tab";
    }

    public List<String> n() {
        String clickThroughUrl = this.e.getBidInfo().getClickBean().getClickThroughUrl();
        if (F.c(clickThroughUrl)) {
            return Collections.singletonList(clickThroughUrl);
        }
        return Collections.emptyList();
    }

    public boolean o() {
        return this.c.q() != null && this.c.q().b(this.c.getSlotKey(), "tanx_native_reward_support_quiz", 0) == 1;
    }

    public int p() {
        return 0;
    }

    public String q() {
        return "";
    }

    public String r() {
        return "";
    }

    public int s() {
        return 0;
    }

    public String t() {
        return "";
    }

    public boolean u() {
        return false;
    }

    public String v() {
        return this.e.getBidInfo().getCreativeItem().getAdvLogo();
    }

    public String w() {
        return "";
    }

    public boolean x() {
        return this.h;
    }

    public String y() {
        return this.e.getBidInfo().getDeepLinkUrl();
    }

    public boolean z() {
        return this.g;
    }

    public boolean a(Context context, TanxAdView tanxAdView) {
        if (this.a.get()) {
            return false;
        }
        this.a.set(true);
        a aVar = new a(tanxAdView);
        this.b = aVar;
        f.a(context, aVar, this.c, this, this.d, (IDownloadConfirmListener) null);
        return true;
    }

    public void b(boolean z) {
        this.h = z;
    }

    public String getStyle() {
        int i = this.f;
        if (i == 1) {
            return "61";
        }
        if (i == 9) {
            return "95";
        }
        if (i == 4) {
            return "24";
        }
        if (i == 5) {
            return "71";
        }
        d.a("tanx native reward not found target style, createType: " + this.f + " ,style: ");
        return "";
    }

    public void a(boolean z) {
        this.g = z;
    }

    public boolean a() {
        return this.e != null;
    }
}
