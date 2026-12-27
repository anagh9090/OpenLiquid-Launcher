package com.google.android.gms.internal.ads;

import android.os.ParcelFileDescriptor;
import android.util.Base64;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeoutException;
import o0.C1981b;
import o0.C1982c;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.google.android.gms.internal.ads.Tf, reason: case insensitive filesystem */
/* loaded from: classes.dex */
public final /* synthetic */ class C0373Tf implements Gv {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10321a;

    public /* synthetic */ C0373Tf(int i6) {
        this.f10321a = i6;
    }

    /* JADX WARN: Type inference failed for: r9v68, types: [java.util.AbstractCollection, java.util.List] */
    @Override // com.google.android.gms.internal.ads.Gv
    public final W2.a k(Object obj) {
        InputStreamReader inputStreamReader;
        StringBuilder sb;
        char[] cArr;
        int i6 = 7;
        int i7 = 2;
        String str = null;
        String str2 = "";
        int i8 = -1;
        int i9 = 0;
        int i10 = 1;
        switch (this.f10321a) {
            case 0:
                Throwable th = (Throwable) obj;
                if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.x9)).booleanValue()) {
                    A1.r.f67A.g.j("GetTopicsApiWithRecordObservationActionHandlerUnsampled", th);
                } else {
                    A1.r.f67A.g.h("GetTopicsApiWithRecordObservationActionHandler", th);
                }
                C1104pu c1104pu = AbstractC1191ru.f14031l;
                return At.Q(new C1981b(Iu.f8795o));
            case 1:
                return (W2.a) obj;
            case 2:
                com.google.android.gms.ads.internal.util.E.l();
                return Tv.f10353l;
            case 3:
                return At.N(((ExecutionException) obj).getCause());
            case 4:
                return At.N(new Xl(5));
            case 5:
                return Tv.f10353l;
            case 6:
                return At.Q(((C1052om) obj).f13428a);
            case 7:
                Throwable th2 = (ExecutionException) obj;
                if (th2.getCause() != null) {
                    th2 = th2.getCause();
                }
                return At.N(th2);
            case 8:
                Throwable th3 = (ExecutionException) obj;
                if (th3.getCause() != null) {
                    th3 = th3.getCause();
                }
                return At.N(th3);
            case 9:
                Throwable th4 = (ExecutionException) obj;
                if (th4.getCause() != null) {
                    th4 = th4.getCause();
                }
                return At.N(th4);
            case 10:
                return Tv.f10353l;
            case 11:
                InputStream inputStream = (InputStream) obj;
                JSONObject jSONObject = new JSONObject();
                if (inputStream == null) {
                    return At.Q(jSONObject);
                }
                try {
                    com.google.android.gms.ads.internal.util.J j6 = A1.r.f67A.f70c;
                    inputStreamReader = new InputStreamReader(inputStream);
                    sb = new StringBuilder(8192);
                    cArr = new char[2048];
                } catch (IOException | JSONException e) {
                    A1.r.f67A.g.i("AdsServiceSignalTask.startAdsServiceSignalTask", e);
                }
                while (true) {
                    int read = inputStreamReader.read(cArr);
                    if (read != -1) {
                        sb.append(cArr, 0, read);
                    } else {
                        jSONObject = new JSONObject(sb.toString());
                        return At.Q(jSONObject);
                    }
                }
            case 12:
                ParcelFileDescriptor[] createPipe = ParcelFileDescriptor.createPipe();
                ParcelFileDescriptor parcelFileDescriptor = createPipe[0];
                AbstractC0257Bd.f7309a.execute(new Ym(i6, (InputStream) obj, createPipe[1]));
                return At.Q(parcelFileDescriptor);
            case 13:
                Dm dm = (Dm) obj;
                JSONObject jSONObject2 = new JSONObject();
                try {
                    jSONObject2.put("response", dm.f7815a);
                    JSONObject jSONObject3 = new JSONObject();
                    for (String str3 : dm.f7816b.keySet()) {
                        if (str3 != null) {
                            List<String> list = (List) dm.f7816b.get(str3);
                            JSONArray jSONArray = new JSONArray();
                            for (String str4 : list) {
                                if (str4 != null) {
                                    jSONArray.put(str4);
                                }
                            }
                            jSONObject3.put(str3, jSONArray);
                        }
                    }
                    jSONObject2.put("headers", jSONObject3);
                    Object obj2 = dm.f7817c;
                    if (obj2 != null) {
                        jSONObject2.put("body", obj2);
                    }
                    jSONObject2.put("latency", dm.f7818d);
                    return At.Q(new ByteArrayInputStream(jSONObject2.toString().getBytes(StandardCharsets.UTF_8)));
                } catch (JSONException e4) {
                    E1.k.h("Error converting response to JSONObject: ".concat(String.valueOf(e4.getMessage())));
                    throw new JSONException("Parsing HTTP Response: ".concat(String.valueOf(e4.getCause())));
                }
            case 14:
                return At.Q(new ByteArrayInputStream(((JSONObject) obj).toString().getBytes(StandardCharsets.UTF_8)));
            case 15:
                ParcelFileDescriptor[] createPipe2 = ParcelFileDescriptor.createPipe();
                ParcelFileDescriptor parcelFileDescriptor2 = createPipe2[0];
                AbstractC0257Bd.f7309a.execute(new Ym(i6, (InputStream) obj, createPipe2[1]));
                return At.Q(parcelFileDescriptor2);
            case 16:
                return At.Q(new Qo((String) obj, i10));
            case 17:
                if (((Throwable) obj) instanceof TimeoutException) {
                    return At.Q(new So(0));
                }
                return At.Q(new So(1));
            case 18:
                Q1.b bVar = (Q1.b) obj;
                if (bVar == null) {
                    return At.Q(new C0573dp(str, i8, i9));
                }
                return At.Q(new C0573dp(bVar.f2701a, bVar.f2702b, i9));
            case 19:
                C1981b c1981b = (C1981b) obj;
                if (c1981b == null) {
                    return At.Q(new C0573dp(str2, i10, i10));
                }
                EB x2 = FB.x();
                for (C1982c c1982c : c1981b.f23248a) {
                    CB x5 = DB.x();
                    int i11 = c1982c.f23251c;
                    x5.e();
                    ((DB) x5.f8546l).zzc = i11;
                    x5.e();
                    ((DB) x5.f8546l).zzd = c1982c.f23250b;
                    x5.e();
                    ((DB) x5.f8546l).zze = c1982c.f23249a;
                    DB db = (DB) x5.b();
                    x2.e();
                    FB.y((FB) x2.f8546l, db);
                }
                return At.Q(new C0573dp(Base64.encodeToString(((FB) x2.b()).d(), 1), i10, i10));
            case 20:
                Q1.b bVar2 = (Q1.b) obj;
                if (bVar2 == null) {
                    return At.Q(new C0573dp(str, i8, i7));
                }
                return At.Q(new C0573dp(bVar2.f2701a, bVar2.f2702b, i7));
            case C0898l7.zzm /* 21 */:
                return Tv.f10353l;
            default:
                return At.Q("");
        }
    }
}
