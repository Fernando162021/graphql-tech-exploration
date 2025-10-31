import Truck from "../models/Truck.js";
import Package from "../models/Package.js";
import Route from "../models/Route.js";
import Warehouse from "../models/Warehouse.js";

export default {
    async trucks(_, { filter = {} }) {
        const q = {};
        if (filter.status) q.status = filter.status;
        if (filter.driverId) q.driver = filter.driverId;
        if (filter.plate) q.plate = filter.plate;

        let trucks = await Truck.find(q).lean();

        if (filter.zone) {
            const whs = await Warehouse.find({ "location.zone": filter.zone }).select("_id").lean();
            if (!whs.length) return [];

            const whsIds = whs.map(w => w._id);
            const routes = await Route.find({ warehouse: { $in: whsIds } }).select("_id").lean();
            if (!routes.length) return [];

            const routeIds = routes.map(r => r._id);
            
            const packages = await Package.find({ route: { $in: routeIds } }).select("truck").lean();

            const truckIds = new Set(packages.map(p => p.truck).filter(Boolean));
            
            trucks = trucks.filter(t => truckIds.has(t._id.toString()));
        }
        return Truck.find(q).lean();
    },

    async truck(_, { id }) {
        return Truck.findById(id).lean();
    }
}