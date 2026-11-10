@Service
@RequiredArgsConstructor
public class NewsServiceImpl implements NewsService {

    private final RestTemplate restTemplate;

    @Value("${data-provider.base-url:http://localhost:8080/api/v1}")
    private String dataProviderBaseUrl;

    @Override
    public List<NewsItemResponse> getCompanyNews(String symbol) {
        try {
            String url = dataProviderBaseUrl + "/news/" + symbol;
            List<NewsItemResponse> result = restTemplate.exchange(
                    url,
                    HttpMethod.GET,
                    null,
                    new ParameterizedTypeReference<List<NewsItemResponse>>() {}
            ).getBody();
            return result != null ? result : Collections.emptyList();
        } catch (Exception e) {
            return Collections.emptyList();
        }
    }
}