package E1;

import android.util.JsonWriter;
import java.io.IOException;
import java.io.StringWriter;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import q3.C2030b;

/* loaded from: classes.dex */
public final class j {

    /* renamed from: c, reason: collision with root package name */
    public static boolean f1073c = false;

    /* renamed from: d, reason: collision with root package name */
    public static boolean f1074d = false;

    /* renamed from: a, reason: collision with root package name */
    public final List f1075a;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f1072b = new Object();
    public static final HashSet e = new HashSet(Arrays.asList(new String[0]));

    public j() {
        List asList;
        if (!c()) {
            asList = new ArrayList();
        } else {
            asList = Arrays.asList("network_request_".concat(String.valueOf(UUID.randomUUID().toString())));
        }
        this.f1075a = asList;
    }

    public static boolean c() {
        boolean z5;
        synchronized (f1072b) {
            try {
                z5 = false;
                if (f1073c && f1074d) {
                    z5 = true;
                }
            } finally {
            }
        }
        return z5;
    }

    public static void e(JsonWriter jsonWriter, Map map) {
        if (map == null) {
            return;
        }
        jsonWriter.name("headers").beginArray();
        Iterator it = map.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            String str = (String) entry.getKey();
            if (!e.contains(str)) {
                if (entry.getValue() instanceof List) {
                    for (String str2 : (List) entry.getValue()) {
                        jsonWriter.beginObject();
                        jsonWriter.name("name").value(str);
                        jsonWriter.name("value").value(str2);
                        jsonWriter.endObject();
                    }
                } else if (entry.getValue() instanceof String) {
                    jsonWriter.beginObject();
                    jsonWriter.name("name").value(str);
                    jsonWriter.name("value").value((String) entry.getValue());
                    jsonWriter.endObject();
                } else {
                    k.e("Connection headers should be either Map<String, String> or Map<String, List<String>>");
                    break;
                }
            }
        }
        jsonWriter.endArray();
    }

    public final void a(HttpURLConnection httpURLConnection, byte[] bArr) {
        HashMap hashMap;
        if (!c()) {
            return;
        }
        if (httpURLConnection.getRequestProperties() == null) {
            hashMap = null;
        } else {
            hashMap = new HashMap(httpURLConnection.getRequestProperties());
        }
        d("onNetworkRequest", new C2030b(new String(httpURLConnection.getURL().toString()), new String(httpURLConnection.getRequestMethod()), (Map) hashMap, bArr));
    }

    public final void b(HttpURLConnection httpURLConnection, int i6) {
        HashMap hashMap;
        if (c()) {
            String str = null;
            if (httpURLConnection.getHeaderFields() == null) {
                hashMap = null;
            } else {
                hashMap = new HashMap(httpURLConnection.getHeaderFields());
            }
            d("onNetworkResponse", new h(i6, (Map) hashMap));
            if (i6 < 200 || i6 >= 300) {
                try {
                    str = httpURLConnection.getResponseMessage();
                } catch (IOException e4) {
                    k.h("Can not get error message from error HttpURLConnection\n".concat(String.valueOf(e4.getMessage())));
                }
                d("onNetworkRequestError", new g(str, 0));
            }
        }
    }

    public final void d(String str, i iVar) {
        StringWriter stringWriter = new StringWriter();
        JsonWriter jsonWriter = new JsonWriter(stringWriter);
        try {
            jsonWriter.beginObject();
            jsonWriter.name("timestamp").value(System.currentTimeMillis());
            jsonWriter.name("event").value(str);
            jsonWriter.name("components").beginArray();
            Iterator it = this.f1075a.iterator();
            while (it.hasNext()) {
                jsonWriter.value((String) it.next());
            }
            jsonWriter.endArray();
            iVar.k(jsonWriter);
            jsonWriter.endObject();
            jsonWriter.flush();
            jsonWriter.close();
        } catch (IOException unused) {
            k.f();
        }
        String stringWriter2 = stringWriter.toString();
        synchronized (j.class) {
            try {
                k.g("GMA Debug BEGIN");
                int i6 = 0;
                while (i6 < stringWriter2.length()) {
                    int i7 = i6 + 4000;
                    k.g("GMA Debug CONTENT ".concat(String.valueOf(stringWriter2.substring(i6, Math.min(i7, stringWriter2.length())))));
                    i6 = i7;
                }
                k.g("GMA Debug FINISH");
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
