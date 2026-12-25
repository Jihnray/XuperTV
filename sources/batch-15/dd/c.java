package dd;

import android.text.TextUtils;
import com.google.gson.Gson;
import com.google.gson.TypeAdapter;
import core.request.converterFactory.bean.EncryptJsonBean;
import core.request.converterFactory.bean.ResultException;
import core.request.result.BaseResult;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import okhttp3.ResponseBody;
import retrofit2.Converter;

/* JADX INFO: loaded from: /data/user/0/com.apktools.app.decompile/cache/managed/decompile/jadx-temp/session-0/classes2.dex */
public final class c<T> implements Converter<ResponseBody, T> {
    private final String a = "GsonDResponseBodyConverter";
    private final Gson b;
    private final TypeAdapter<T> c;
    private final Type d;
    private final Annotation[] e;
    private boolean f;
    private d g;
    private boolean h;

    private boolean d(Annotation[] annotationArr) {
        for (Annotation annotation : annotationArr) {
            if (annotation.toString().contains("needEncrypt:false")) {
                return false;
            }
        }
        return true;
    }

    private boolean e(Annotation[] annotationArr) {
        if (annotationArr == null || annotationArr.length <= 0) {
            return true;
        }
        for (Annotation annotation : annotationArr) {
            if (annotation.toString().contains("ProcessResult:false")) {
                return false;
            }
        }
        return true;
    }

    public c(Gson gson, TypeAdapter<T> typeAdapter, Type type, Annotation[] annotationArr, d dVar) {
        this.b = gson;
        this.c = typeAdapter;
        this.d = type;
        this.e = annotationArr;
        this.f = e(annotationArr);
        this.g = dVar;
        this.h = d(annotationArr);
    }

    private <T> T c(String str) {
        if (kd.c.e() && this.h) {
            EncryptJsonBean encryptJsonBean = (EncryptJsonBean) this.b.fromJson(str, EncryptJsonBean.class);
            if (encryptJsonBean != null && !TextUtils.isEmpty(encryptJsonBean.getData())) {
                return (T) this.b.fromJson(str.replace("\"" + encryptJsonBean.getData() + "\"", this.g.a(encryptJsonBean.getData())), this.d);
            }
            return (T) this.b.fromJson(str, this.d);
        }
        return (T) this.b.fromJson(str, this.d);
    }

    /* JADX INFO: renamed from: b, reason: from bridge method before code generation */
    public T a(ResponseBody responseBody) throws ResultException {
        String strString = responseBody.string();
        BaseResult baseResult = (BaseResult) this.b.fromJson(strString, BaseResult.class);
        if (this.f) {
            if ("0".equals(baseResult.getReturnCode())) {
                return c(strString);
            }
            String returnCode = baseResult.getReturnCode();
            if ("portal400002".equalsIgnoreCase(returnCode)) {
                returnCode = "ed2";
            }
            throw new ResultException(returnCode, baseResult.getErrorMessage());
        }
        return c(strString);
    }
}
