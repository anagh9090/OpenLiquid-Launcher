package E1;

import android.net.Uri;
import java.io.IOException;
import java.io.Serializable;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class d extends Thread {

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ int f1059k;

    /* renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Serializable f1060l;

    public /* synthetic */ d(int i6, Serializable serializable) {
        this.f1059k = i6;
        this.f1060l = serializable;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        switch (this.f1059k) {
            case 0:
                new m(null).e((String) this.f1060l);
                return;
            default:
                Uri.Builder buildUpon = Uri.parse("https://pagead2.googlesyndication.com/pagead/gen_204?id=gmob-apps").buildUpon();
                HashMap hashMap = (HashMap) this.f1060l;
                for (String str : hashMap.keySet()) {
                    buildUpon.appendQueryParameter(str, (String) hashMap.get(str));
                }
                String uri = buildUpon.build().toString();
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(uri).openConnection();
                    try {
                        int responseCode = httpURLConnection.getResponseCode();
                        if (responseCode < 200 || responseCode >= 300) {
                            new StringBuilder(String.valueOf(uri).length() + 65);
                        }
                        httpURLConnection.disconnect();
                        return;
                    } catch (Throwable th) {
                        httpURLConnection.disconnect();
                        throw th;
                    }
                } catch (IOException e) {
                    e = e;
                    String message = e.getMessage();
                    new StringBuilder(String.valueOf(message).length() + String.valueOf(uri).length() + 27);
                    return;
                } catch (IndexOutOfBoundsException e4) {
                    String message2 = e4.getMessage();
                    new StringBuilder(String.valueOf(message2).length() + String.valueOf(uri).length() + 32);
                    return;
                } catch (RuntimeException e6) {
                    e = e6;
                    String message3 = e.getMessage();
                    new StringBuilder(String.valueOf(message3).length() + String.valueOf(uri).length() + 27);
                    return;
                } finally {
                }
        }
    }
}
