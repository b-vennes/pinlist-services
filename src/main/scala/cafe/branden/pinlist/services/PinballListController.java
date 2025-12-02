package cafe.branden.pinlist.services;

import cafe.branden.pinlist.services.commands.AddTables;
import cafe.branden.pinlist.services.commands.AddTablesResponse;
import cafe.branden.pinlist.services.commands.CreateList;
import cafe.branden.pinlist.services.commands.CreateListResponse;
import cafe.branden.pinlist.services.queries.PinballTableView;
import cafe.branden.pinlist.services.queries.PinballTablesListView;
import cafe.branden.pinlist.services.queries.QueryTablesListsResponse;
import cafe.branden.pinlist.services.queries.QueryTablesResponse;
import cafe.branden.pinlist.services.repositories.PinballTableRepository;
import cafe.branden.pinlist.services.repositories.PinballTablesListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@RestController
public class PinballListController {

    private final static Logger LOGGER = LoggerFactory.getLogger(PinballListController.class);

    @Autowired
    private PinballTableRepository pinballTables;
    @Autowired
    private PinballTablesListRepository pinballTablesLists;

    @PostMapping(
            path = "/create",
            consumes = MediaType.APPLICATION_XML_VALUE,
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public CreateListResponse create(@RequestBody CreateList command) {
        LOGGER.info("Received create list command. {}", command);

        CreateListResponse response = PinballLists
                .createList(command, pinballTablesLists);

        return response;
    }

    @PostMapping(
            path = "/add-tables",
            consumes = MediaType.APPLICATION_XML_VALUE,
            produces = MediaType.APPLICATION_XML_VALUE
    )
    public AddTablesResponse addTables(@RequestBody AddTables command) {
        LOGGER.info("Received add tables command. {}", command);

        AddTablesResponse result = PinballLists
                .addTables(command, pinballTables);

        return result;
    }

    @GetMapping(path = "/query", produces = MediaType.APPLICATION_XML_VALUE)
    public QueryTablesListsResponse queryLists(
            @RequestParam int page,
            @RequestParam int pageSize
    ) {
        LOGGER.info("Received lists query. [page={},pageSize={}]", page, pageSize);

        Page<PinballTablesListView> results = pinballTablesLists
                .findAllByOwner(
                        "everyone",
                        Pageable.ofSize(pageSize).withPage(page)
                )
                .map(PinballTablesListView::fromDataEntity);

        return new QueryTablesListsResponse(results.toList());
    }

    @GetMapping(path = "/tables/query", produces = MediaType.APPLICATION_XML_VALUE)
    public QueryTablesResponse queryTables(
            @RequestParam long id,
            @RequestParam int page,
            @RequestParam int pageSize
    ) {
        LOGGER.info("Received tables query. [id={},page={},pageSize={}]", id, page, pageSize);

        Page<PinballTableView> results = pinballTables
                .findAllByListID(
                        id,
                        Pageable.ofSize(pageSize).withPage(page)
                )
                .map(PinballTableView::fromDataEntity);

        return new QueryTablesResponse(results.toList());
    }
}
