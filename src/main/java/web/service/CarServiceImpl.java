package web.service;
import org.springframework.stereotype.Service;
import java.util.List;
import web.model.Car;

@Service
public class CarServiceImpl implements CarService {

    @Override
    public List<Car> getCars(List<Car> cars, int count) {
        if (count <= 0 || count >= cars.size()) {
            return cars;
        }
        return cars.subList(0, count);
    }
}