package K1;

import android.os.Bundle;
import android.util.JsonReader;
import com.google.android.gms.internal.ads.AbstractC1293u7;
import com.google.android.gms.internal.ads.C0910lc;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final String f1958a;

    /* renamed from: b, reason: collision with root package name */
    public String f1959b;

    /* renamed from: c, reason: collision with root package name */
    public final C0910lc f1960c;

    /* renamed from: d, reason: collision with root package name */
    public final Bundle f1961d = new Bundle();
    public final long e;

    /* renamed from: f, reason: collision with root package name */
    public final long f1962f;

    public n(JsonReader jsonReader, C0910lc c0910lc) {
        C0910lc c0910lc2;
        Bundle bundle;
        char c6;
        this.e = -1L;
        this.f1962f = -1L;
        this.f1960c = c0910lc;
        HashMap hashMap = new HashMap();
        jsonReader.beginObject();
        String str = "";
        while (jsonReader.hasNext()) {
            String nextName = jsonReader.nextName();
            nextName = nextName == null ? "" : nextName;
            switch (nextName.hashCode()) {
                case -1573145462:
                    if (nextName.equals("start_time")) {
                        c6 = 2;
                        break;
                    }
                    break;
                case -995427962:
                    if (nextName.equals("params")) {
                        c6 = 0;
                        break;
                    }
                    break;
                case -271442291:
                    if (nextName.equals("signal_dictionary")) {
                        c6 = 1;
                        break;
                    }
                    break;
                case 1725551537:
                    if (nextName.equals("end_time")) {
                        c6 = 3;
                        break;
                    }
                    break;
            }
            c6 = 65535;
            if (c6 != 0) {
                if (c6 != 1) {
                    if (c6 != 2) {
                        if (c6 != 3) {
                            jsonReader.skipValue();
                        } else {
                            this.f1962f = jsonReader.nextLong();
                        }
                    } else {
                        this.e = jsonReader.nextLong();
                    }
                } else {
                    hashMap = new HashMap();
                    jsonReader.beginObject();
                    while (jsonReader.hasNext()) {
                        hashMap.put(jsonReader.nextName(), jsonReader.nextString());
                    }
                    jsonReader.endObject();
                }
            } else {
                str = jsonReader.nextString();
            }
        }
        this.f1958a = str;
        jsonReader.endObject();
        for (Map.Entry entry : hashMap.entrySet()) {
            if (entry.getKey() != null && entry.getValue() != null) {
                this.f1961d.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        if (((Boolean) B1.r.f441d.f444c.a(AbstractC1293u7.f14513S1)).booleanValue() && (c0910lc2 = this.f1960c) != null && (bundle = c0910lc2.f12942w) != null) {
            bundle.putLong("get-signals-sdkcore-start", this.e);
            this.f1960c.f12942w.putLong("get-signals-sdkcore-end", this.f1962f);
        }
    }
}
