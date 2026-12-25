package androidx.appcompat.widget;

import android.view.textclassifier.TextClassificationManager;
import android.view.textclassifier.TextClassifier;
import android.widget.TextView;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes.dex */
final class l0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f901a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextClassifier f902b;

    public TextClassifier a() {
        TextClassifier textClassifier = this.f902b;
        if (textClassifier != null) {
            return textClassifier;
        }
        TextClassificationManager textClassificationManagerA = i0.a(this.f901a.getContext().getSystemService(g0.a()));
        return textClassificationManagerA != null ? textClassificationManagerA.getTextClassifier() : TextClassifier.NO_OP;
    }

    public void b(TextClassifier textClassifier) {
        this.f902b = textClassifier;
    }

    l0(TextView textView) {
        this.f901a = (TextView) w.g.g(textView);
    }
}
