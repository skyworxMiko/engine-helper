package com.ilkeiapps.slik.indexhelper.retrofit;

import com.google.gson.*;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.concurrent.TimeUnit;

@Service
public class M2MRetrofitService {

    @Value("${cbas.engine.core.endpoint}")
    private String m2mUrl;

    @Bean
    public IM2M getConsentService() {
        return providedRetrofitBuilder().build().create(IM2M.class);
    }

    private Retrofit.Builder providedRetrofitBuilder() {
        return new Retrofit.Builder()
                .baseUrl(m2mUrl)
                .client(provideOkHttpClient(provideHttpLoggingInterceptor(), null))
                .addConverterFactory(GsonConverterFactory.create(provideGson()));
    }

    private OkHttpClient provideOkHttpClient(HttpLoggingInterceptor httpLoggingInterceptor, Proxy proxy) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();

        try {
            final SSLContext sslContext = SSLContext.getInstance(SSLManager.SSL);
            sslContext.init(null, new TrustManager[]{SSLManager.trustManager}, new java.security.SecureRandom());
            final SSLSocketFactory sslSocketFactory = sslContext.getSocketFactory();
            builder.sslSocketFactory(sslSocketFactory, SSLManager.trustManager);
            builder.hostnameVerifier((hostname, sslSession) -> SSLManager.isVerifiedUrl(hostname));
        } catch (KeyManagementException | NoSuchAlgorithmException e) {
        }

        builder.readTimeout(10, TimeUnit.MINUTES);
        builder.connectTimeout(10, TimeUnit.MINUTES);
        builder.followRedirects(true);
        builder.addInterceptor(httpLoggingInterceptor);

        return builder.build();
    }

    private HttpLoggingInterceptor provideHttpLoggingInterceptor() {
        HttpLoggingInterceptor httpLoggingInterceptor = new HttpLoggingInterceptor();
        httpLoggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        return httpLoggingInterceptor;
    }

    private Gson provideGson() {
        return new GsonBuilder().registerTypeAdapter(LocalDateTime.class, new JsonDeserializer() {
                    @Override
                    public LocalDateTime deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
                        LocalDateTime ld = null;
                        try {
                            ld = LocalDateTime.parse(json.getAsString(), DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
                        } catch (Exception e) {
                            try {
                                ld = LocalDateTime.parse(json.getAsString());
                            } catch (Exception e1) {
                                /* ignore */
                            }
                        }

                        return ld;
                    }
                }).registerTypeAdapter(LocalDate.class, new JsonDeserializer() {
                    @Override
                    public LocalDate deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
                        LocalDate ld = null;
                        try {
                            ld = LocalDate.parse(json.getAsString(), DateTimeFormatter.ofPattern("yyyyMMdd"));
                        } catch (Exception e) {
                            try {
                                ld = LocalDate.parse(json.getAsString());
                            } catch (Exception e1) {
                                /* ignore */
                            }
                        }

                        return ld;
                    }
                })
                .setPrettyPrinting()
                .create();
    }
}
