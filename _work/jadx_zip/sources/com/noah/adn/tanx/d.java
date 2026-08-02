package com.noah.adn.tanx;

import android.content.Context;
import android.os.SystemClock;
import android.util.Pair;
import com.alimm.tanx.core.ad.ad.reward.IRewardBatchRequestListener;
import com.alimm.tanx.core.ad.ad.reward.IRewardRequestListener;
import com.alimm.tanx.core.ad.ad.reward.model.RewardInfo;
import com.alimm.tanx.core.ad.bean.RewardParam;
import com.alimm.tanx.core.ad.bean.RewardRequestBean;
import com.alimm.tanx.core.ad.listener.reward.ITanxRewardRequest;
import com.alimm.tanx.core.request.TanxError;
import com.alimm.tanx.core.utils.LogUtils;
import com.alimm.tanx.ui.TanxSdk;
import com.noah.adn.tanx.a;
import com.noah.api.IRewardsQueryCallback;
import com.noah.baseutil.F;
import com.noah.baseutil.k;
import com.noah.common.ThreadManager;
import com.noah.logger.util.RunLog;
import com.noah.sdk.business.rewards.i;
import com.noah.sdk.business.rewards.j;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: ProGuard */
/* loaded from: /workspace/_work/zip_extract/classes.dex */
public class d {
    public static final String a = "TanxRewardVideoQuery";

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class a implements Runnable {
        public final /* synthetic */ AtomicBoolean a;
        public final /* synthetic */ IRewardsQueryCallback b;

        public a(AtomicBoolean atomicBoolean, IRewardsQueryCallback iRewardsQueryCallback) {
            this.a = atomicBoolean;
            this.b = iRewardsQueryCallback;
        }

        @Override // java.lang.Runnable
        public void run() {
            RunLog.i(d.a, "queryRewards: timeout", new Object[0]);
            if (this.a.getAndSet(true)) {
                return;
            }
            this.b.onResult(-2, -1, (Map) null);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class b implements IRewardRequestListener {
        public final /* synthetic */ com.noah.adn.tanx.a a;
        public final /* synthetic */ AtomicBoolean b;
        public final /* synthetic */ Runnable c;
        public final /* synthetic */ IRewardsQueryCallback d;
        public final /* synthetic */ com.noah.sdk.business.engine.c e;
        public final /* synthetic */ com.noah.sdk.business.config.server.a f;
        public final /* synthetic */ long g;
        public final /* synthetic */ String h;

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements a.b {
            public final /* synthetic */ boolean a;
            public final /* synthetic */ Map b;

            /* compiled from: ProGuard */
            /* renamed from: com.noah.adn.tanx.d$b$a$a, reason: collision with other inner class name */
            /* loaded from: /workspace/_work/zip_extract/classes.dex */
            public class RunnableC0009a implements Runnable {
                public final /* synthetic */ int a;

                /* compiled from: ProGuard */
                /* renamed from: com.noah.adn.tanx.d$b$a$a$a, reason: collision with other inner class name */
                /* loaded from: /workspace/_work/zip_extract/classes.dex */
                public class RunnableC0010a implements Runnable {
                    public final /* synthetic */ long a;

                    public RunnableC0010a(long j) {
                        this.a = j;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        b bVar = b.this;
                        new h(bVar.h, bVar.f.F(), this.a).b(com.noah.sdk.business.engine.a.c());
                    }
                }

                public RunnableC0009a(int i) {
                    this.a = i;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.b.getAndSet(true)) {
                        return;
                    }
                    ThreadManager.removeRunnable(b.this.c);
                    a aVar = a.this;
                    b bVar = b.this;
                    IRewardsQueryCallback iRewardsQueryCallback = bVar.d;
                    int i = this.a;
                    iRewardsQueryCallback.onResult(0, i, j.a(bVar.e, bVar.f, aVar.b, i, true));
                    long uptimeMillis = SystemClock.uptimeMillis();
                    b bVar2 = b.this;
                    long j = uptimeMillis - bVar2.g;
                    long globalSdkConfigLong = bVar2.e.c().e().getGlobalSdkConfigLong("tanx_query_rewards_interval", 2000L);
                    RunLog.i(d.a, "query rewards req interval: %d", new Object[]{Long.valueOf(globalSdkConfigLong)});
                    ThreadManager.postDelayed(1, new RunnableC0010a(globalSdkConfigLong), j >= globalSdkConfigLong ? 0L : globalSdkConfigLong - j);
                }
            }

            public a(boolean z, Map map) {
                this.a = z;
                this.b = map;
            }

            @Override // com.noah.adn.tanx.a.b
            public void a(int i) {
                if (this.a) {
                    ThreadManager.post(1, new RunnableC0009a(i));
                } else {
                    b bVar = b.this;
                    bVar.d.onResult(1, i, j.a(bVar.e, bVar.f, this.b, i, false));
                }
            }
        }

        /* compiled from: ProGuard */
        /* renamed from: com.noah.adn.tanx.d$b$b, reason: collision with other inner class name */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class RunnableC0011b implements Runnable {
            public RunnableC0011b() {
            }

            @Override // java.lang.Runnable
            public void run() {
                if (b.this.b.getAndSet(true)) {
                    return;
                }
                ThreadManager.removeRunnable(b.this.c);
                b.this.d.onResult(2, -1, (Map) null);
            }
        }

        public b(com.noah.adn.tanx.a aVar, AtomicBoolean atomicBoolean, Runnable runnable, IRewardsQueryCallback iRewardsQueryCallback, com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar2, long j, String str) {
            this.a = aVar;
            this.b = atomicBoolean;
            this.c = runnable;
            this.d = iRewardsQueryCallback;
            this.e = cVar;
            this.f = aVar2;
            this.g = j;
            this.h = str;
        }

        public void onError(TanxError tanxError) {
            RunLog.e(d.a, "queryRewards: error: %d, %s", new Object[]{Integer.valueOf(tanxError.getCode()), tanxError.getMessage()});
            ThreadManager.post(1, new RunnableC0011b());
        }

        public void onRewardArrived(boolean z, int i, Map<String, Object> map) {
            RunLog.i(d.a, "queryRewards: onRewardArrived: valid:%s, type: %d", new Object[]{Boolean.valueOf(z), Integer.valueOf(i)});
            this.a.a(i, new a(z, map));
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class c implements IRewardBatchRequestListener {
        public final /* synthetic */ String a;
        public final /* synthetic */ List b;
        public final /* synthetic */ com.noah.sdk.business.engine.c c;
        public final /* synthetic */ Map d;
        public final /* synthetic */ IRewardsQueryCallback e;

        public c(String str, List list, com.noah.sdk.business.engine.c cVar, Map map, IRewardsQueryCallback iRewardsQueryCallback) {
            this.a = str;
            this.b = list;
            this.c = cVar;
            this.d = map;
            this.e = iRewardsQueryCallback;
        }

        public void onError(TanxError tanxError) {
            RunLog.i("Noah-Reward", "Tanx onRewardArrived：error：" + tanxError.toString(), new Object[0]);
            LogUtils.d(d.a, "onRewardArrived：error：" + tanxError.toString());
            IRewardsQueryCallback iRewardsQueryCallback = this.e;
            if (iRewardsQueryCallback != null) {
                iRewardsQueryCallback.onResult(2, -1, (Map) null);
            }
        }

        public void onRewardArrived(List<RewardInfo> list) {
            RunLog.i("Noah-Reward", "Tanx queryRewardsBatch result uid:" + this.a + " pids: " + this.b + " rewardInfoList: " + list, new Object[0]);
            ArrayList arrayList = new ArrayList();
            for (RewardInfo rewardInfo : list) {
                if (rewardInfo != null) {
                    RunLog.i("Noah-Reward", "Tanx queryRewardsBatch onRewardArrived：isRewardValid：" + rewardInfo.isRewardValid() + ",rewardType:" + rewardInfo.getRewardType() + ",pid:" + (rewardInfo.getExtraInfo() != null ? rewardInfo.getExtraInfo().get("pid") : ""), new Object[0]);
                    i a = d.a(this.c, rewardInfo, (Map<String, Pair<Integer, String>>) this.d);
                    if (!d.a(arrayList, a)) {
                        arrayList.add(a);
                    }
                }
            }
            if (this.e != null) {
                if (!k.a(arrayList)) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("reward_list", arrayList);
                    hashMap.put("adn_id", "18");
                    this.e.onResult(0, -1, hashMap);
                    return;
                }
                this.e.onResult(1, -1, (Map) null);
            }
        }
    }

    /* compiled from: ProGuard */
    /* renamed from: com.noah.adn.tanx.d$d, reason: collision with other inner class name */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class C0012d implements g {
        @Override // com.noah.adn.tanx.d.g
        public void a(ITanxRewardRequest iTanxRewardRequest, RewardRequestBean rewardRequestBean, IRewardBatchRequestListener iRewardBatchRequestListener) {
            iTanxRewardRequest.orderSuccessBatchReturn(rewardRequestBean, iRewardBatchRequestListener);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class e implements g {
        @Override // com.noah.adn.tanx.d.g
        public void a(ITanxRewardRequest iTanxRewardRequest, RewardRequestBean rewardRequestBean, IRewardBatchRequestListener iRewardBatchRequestListener) {
            iTanxRewardRequest.orderCloseBatchReturn(rewardRequestBean, iRewardBatchRequestListener);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public class f implements IRewardBatchRequestListener {
        public final /* synthetic */ String a;
        public final /* synthetic */ String b;
        public final /* synthetic */ List c;
        public final /* synthetic */ IRewardsQueryCallback d;
        public final /* synthetic */ com.noah.sdk.business.engine.c e;
        public final /* synthetic */ Map f;
        public final /* synthetic */ int g;

        public f(String str, String str2, List list, IRewardsQueryCallback iRewardsQueryCallback, com.noah.sdk.business.engine.c cVar, Map map, int i) {
            this.a = str;
            this.b = str2;
            this.c = list;
            this.d = iRewardsQueryCallback;
            this.e = cVar;
            this.f = map;
            this.g = i;
        }

        public void onError(TanxError tanxError) {
            RunLog.i("Noah-Reward", "[%s][%s][onError:%s]", new Object[]{d.a, this.a, tanxError.toString()});
            IRewardsQueryCallback iRewardsQueryCallback = this.d;
            if (iRewardsQueryCallback != null) {
                iRewardsQueryCallback.onResult(2, -1, (Map) null);
            }
        }

        public void onRewardArrived(List<RewardInfo> list) {
            i a;
            RunLog.i("Noah-Reward", "[%s][%s][onRewardArrived,result uid:%s][pids:%s][rewardInfoList size : %s]", new Object[]{d.a, this.a, this.b, this.c, Integer.valueOf(list == null ? 0 : list.size())});
            if (this.d == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            if (!k.a(list)) {
                for (RewardInfo rewardInfo : list) {
                    if (rewardInfo != null && (a = d.a(this.e, rewardInfo, (Map<String, Pair<Integer, String>>) this.f)) != null) {
                        RunLog.i("Noah-Reward", "[%s][单个订单详情 isRewardValid:%s][rewardSubType:%s][pid:%s][sid:%s]", new Object[]{d.a, Boolean.valueOf(rewardInfo.isRewardValid()), Integer.valueOf(this.g), a.v, a.s});
                        a.C = this.g;
                        d.a(arrayList, a);
                        arrayList.add(a);
                    }
                }
            }
            if (!k.a(arrayList)) {
                HashMap hashMap = new HashMap();
                hashMap.put("reward_list", arrayList);
                hashMap.put("adn_id", "18");
                this.d.onResult(0, -1, hashMap);
                return;
            }
            this.d.onResult(1, -1, (Map) null);
        }
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public interface g {
        void a(ITanxRewardRequest iTanxRewardRequest, RewardRequestBean rewardRequestBean, IRewardBatchRequestListener iRewardBatchRequestListener);
    }

    /* compiled from: ProGuard */
    /* loaded from: /workspace/_work/zip_extract/classes.dex */
    public static class h {
        public final String a;
        public final String b;
        public int c = 0;
        public long d;

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class a implements IRewardRequestListener {
            public final /* synthetic */ Context a;

            public a(Context context) {
                this.a = context;
            }

            public void onError(TanxError tanxError) {
                RunLog.e(d.a, "rewards write off error, code: %d, msg: %s", new Object[]{Integer.valueOf(tanxError.getCode()), tanxError.getMessage()});
                h.this.a(this.a);
            }

            public void onRewardArrived(boolean z, int i, Map<String, Object> map) {
                if (z) {
                    RunLog.i(d.a, "rewards write off suc", new Object[0]);
                } else {
                    RunLog.e(d.a, "rewards rite off error, invalid", new Object[0]);
                    h.this.a(this.a);
                }
            }
        }

        /* compiled from: ProGuard */
        /* loaded from: /workspace/_work/zip_extract/classes.dex */
        public class b implements Runnable {
            public final /* synthetic */ Context a;

            public b(Context context) {
                this.a = context;
            }

            @Override // java.lang.Runnable
            public void run() {
                RunLog.i(d.a, "rewards write off retry...", new Object[0]);
                h.this.b(this.a);
            }
        }

        public h(String str, String str2, long j) {
            this.a = str;
            this.b = str2;
            this.d = j;
        }

        public final void a(Context context) {
            int i = this.c;
            if (i >= 3) {
                RunLog.w(d.a, "rewards write off retry ignored, count full", new Object[0]);
                return;
            }
            long j = this.d;
            this.c = i + 1;
            ThreadManager.postDelayed(1, new b(context), j + (i * j));
        }

        public void b(Context context) {
            TanxSdk.getSDKManager().createRewardRequest(context).queryRewards(new RewardRequestBean().build(this.a, this.b, new RewardParam(false, true, true)), new a(context));
        }
    }

    public static int a(int i) {
        if (i >= 0) {
            return i == 0 ? 1 : 2;
        }
        return 0;
    }

    public static void b(com.noah.sdk.business.engine.c cVar, List<com.noah.sdk.business.config.server.a> list, IRewardsQueryCallback iRewardsQueryCallback) {
        a(1, cVar, list, iRewardsQueryCallback, new C0012d());
    }

    public static void a(com.noah.sdk.business.engine.c cVar, com.noah.sdk.business.config.server.a aVar, IRewardsQueryCallback iRewardsQueryCallback) {
        String d = com.noah.sdk.util.a.d(cVar);
        if (F.c(d)) {
            RunLog.i(a, "queryRewards", new Object[0]);
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            a aVar2 = new a(atomicBoolean, iRewardsQueryCallback);
            TanxSdk.getSDKManager().createRewardRequest(com.noah.sdk.business.engine.a.c()).queryRewards(new RewardRequestBean().build(d, aVar.F(), new RewardParam(false, true, false)), new b(new com.noah.adn.tanx.a(), atomicBoolean, aVar2, iRewardsQueryCallback, cVar, aVar, SystemClock.uptimeMillis(), d));
            ThreadManager.postDelayed(1, aVar2, 30000L);
        }
    }

    public static void a(com.noah.sdk.business.engine.c cVar, Map<String, List<com.noah.sdk.business.config.server.a>> map, IRewardsQueryCallback iRewardsQueryCallback) {
        String d = com.noah.sdk.util.a.d(cVar);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        Iterator<Map.Entry<String, List<com.noah.sdk.business.config.server.a>>> it = map.entrySet().iterator();
        while (it.hasNext()) {
            List<com.noah.sdk.business.config.server.a> value = it.next().getValue();
            if (!k.a(value)) {
                for (com.noah.sdk.business.config.server.a aVar : value) {
                    String F = aVar.F();
                    if (F.c(F) && aVar.i() == 18) {
                        arrayList.add(F);
                        hashMap.put(F, Pair.create(Integer.valueOf(aVar.i()), aVar.U()));
                    }
                }
            }
        }
        if (k.a(arrayList)) {
            if (iRewardsQueryCallback != null) {
                iRewardsQueryCallback.onResult(3, -1, (Map) null);
            }
        } else {
            RewardRequestBean build = new RewardRequestBean().build(d, arrayList, new RewardParam(false, true, true));
            RunLog.i("Noah-Reward", "Tanx queryRewardsBatch uid = [" + d + "] pids = " + arrayList, new Object[0]);
            TanxSdk.getSDKManager().createRewardRequest(com.noah.sdk.business.engine.a.c()).queryRewardsBatchReturn(build, new c(d, arrayList, cVar, hashMap, iRewardsQueryCallback));
        }
    }

    public static void a(com.noah.sdk.business.engine.c cVar, List<com.noah.sdk.business.config.server.a> list, IRewardsQueryCallback iRewardsQueryCallback) {
        a(2, cVar, list, iRewardsQueryCallback, new e());
    }

    public static void a(int i, com.noah.sdk.business.engine.c cVar, List<com.noah.sdk.business.config.server.a> list, IRewardsQueryCallback iRewardsQueryCallback, g gVar) {
        String str = i == 1 ? "查询订单收货" : "查询订单退单";
        String d = com.noah.sdk.util.a.d(cVar);
        ArrayList arrayList = new ArrayList();
        HashMap hashMap = new HashMap();
        for (com.noah.sdk.business.config.server.a aVar : list) {
            String F = aVar.F();
            if (F.c(F) && aVar.i() == 18) {
                arrayList.add(F);
                hashMap.put(F, Pair.create(Integer.valueOf(aVar.i()), aVar.U()));
            }
        }
        a(cVar, str, arrayList, hashMap);
        if (k.a(arrayList)) {
            if (iRewardsQueryCallback != null) {
                iRewardsQueryCallback.onResult(3, -1, (Map) null);
            }
        } else {
            RewardRequestBean build = new RewardRequestBean().build(d, arrayList, new RewardParam(false, true, true));
            RunLog.i("Noah-Reward", "[%s][开始%s][uid=%s][pids=%s]", new Object[]{a, str, d, arrayList});
            gVar.a(TanxSdk.getSDKManager().createRewardRequest(com.noah.sdk.business.engine.a.c()), build, new f(str, d, arrayList, iRewardsQueryCallback, cVar, hashMap, i));
        }
    }

    public static void a(com.noah.sdk.business.engine.c cVar, String str, List<String> list, Map<String, Pair<Integer, String>> map) {
        String b2 = cVar.c().e().b(cVar.getSlotKey(), "tanx_query_order_pids", "");
        if (F.b(b2)) {
            return;
        }
        RunLog.i("Noah-Reward", "[%s][%s][跨端查询下发的扩展pid信息:%s]", new Object[]{a, str, b2});
        for (String str2 : b2.split(",")) {
            String trim = str2.trim();
            if (F.c(trim) && !list.contains(trim)) {
                list.add(trim);
                map.put(trim, Pair.create(18, cVar.getSlotKey()));
            }
        }
    }

    public static boolean a(List<i> list, i iVar) {
        for (i iVar2 : list) {
            if (F.a(iVar2.s, iVar.s)) {
                int a2 = a(iVar2.B) | a(iVar.B);
                if (a2 > 0) {
                    if (a2 == 1) {
                        iVar2.B = 0;
                    } else if (a2 == 2) {
                        iVar2.B = 1;
                    } else if (a2 == 3) {
                        iVar2.B = 2;
                    }
                }
                return true;
            }
        }
        return false;
    }

    public static String a(RewardInfo rewardInfo) {
        return (rewardInfo == null || rewardInfo.getExtraInfo() == null || !(rewardInfo.getExtraInfo().get("pid") instanceof String)) ? "" : (String) rewardInfo.getExtraInfo().get("pid");
    }

    public static i a(com.noah.sdk.business.engine.c cVar, RewardInfo rewardInfo, Map<String, Pair<Integer, String>> map) {
        i iVar = new i();
        String a2 = a(rewardInfo);
        Pair<Integer, String> pair = map.get(a2);
        if (pair == null) {
            return null;
        }
        if (rewardInfo.getExtraInfo() != null) {
            Object obj = rewardInfo.getExtraInfo().get("sessionId");
            if (obj instanceof String) {
                iVar.t = (String) obj;
            }
        }
        iVar.s = (rewardInfo.getExtraInfo() == null || rewardInfo.getExtraInfo().get("sessionId") == null) ? cVar.D() + ((String) pair.second) : (String) rewardInfo.getExtraInfo().get("sessionId");
        iVar.v = a2;
        if (rewardInfo.getExtraInfo() != null) {
            iVar.F = rewardInfo.getExtraInfo().get("completeTime") != null ? (String) rewardInfo.getExtraInfo().get("completeTime") : "";
        }
        iVar.x = System.currentTimeMillis();
        iVar.w = ((Integer) pair.first).intValue();
        iVar.y = rewardInfo.isRewardValid();
        iVar.B = rewardInfo.getRewardType();
        iVar.r = (String) pair.second;
        iVar.A = -1.0d;
        iVar.z = cVar.i();
        iVar.D = cVar.getRequestInfo().rewardRequestType;
        return iVar;
    }
}
